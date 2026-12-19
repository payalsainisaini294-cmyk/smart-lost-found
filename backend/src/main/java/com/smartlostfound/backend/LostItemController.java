
package com.smartlostfound.backend;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
public class LostItemController {

    @Autowired
    private LostItemRepository lostItemRepository;

    @PostMapping("/lost-items")
    public LostItem addLostItem(@RequestBody LostItem item) {

        if (item.getItemName() == null || item.getItemName().isEmpty()) {
            throw new IllegalArgumentException("Item name is required");
        }

        if (item.getLocation() == null || item.getLocation().isEmpty()) {
            throw new IllegalArgumentException("Location is required");
        }

        return lostItemRepository.save(item);
    }

    @GetMapping("/lost-items")
    public List<LostItem> getLostItems() {
        return lostItemRepository.findAll();
    }

    @PutMapping("/lost-items/{id}")
    public LostItem updateLostItem(
            @PathVariable Integer id,
            @RequestBody LostItem updatedItem) {

        Optional<LostItem> optionalItem = lostItemRepository.findById(id);

        if (optionalItem.isEmpty()) {
            throw new RuntimeException("Lost item not found");
        }

        LostItem item = optionalItem.get();

        item.setItemName(updatedItem.getItemName());
        item.setColor(updatedItem.getColor());
        item.setLocation(updatedItem.getLocation());
        item.setDate(updatedItem.getDate());
        item.setDescription(updatedItem.getDescription());

        return lostItemRepository.save(item);
    }

    @DeleteMapping("/lost-items/{id}")
    public String deleteLostItem(@PathVariable Integer id) {

        if (!lostItemRepository.existsById(id)) {
            throw new RuntimeException("Lost item not found");
        }

        lostItemRepository.deleteById(id);

        return "Lost item deleted successfully";
    }
}
