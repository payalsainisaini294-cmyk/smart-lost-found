
package com.smartlostfound.backend;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
public class FoundItemController {

    @Autowired
    private FoundItemRepository foundItemRepository;

    @PostMapping("/found-items")
    public FoundItem addFoundItem(@RequestBody FoundItem item) {

        if (item.getItemName() == null || item.getItemName().isEmpty()) {
            throw new IllegalArgumentException("Item name is required");
        }

        if (item.getLocation() == null || item.getLocation().isEmpty()) {
            throw new IllegalArgumentException("Location is required");
        }

        return foundItemRepository.save(item);
    }

    @GetMapping("/found-items")
    public List<FoundItem> getFoundItems() {
        return foundItemRepository.findAll();
    }

    @PutMapping("/found-items/{id}")
    public FoundItem updateFoundItem(
            @PathVariable Integer id,
            @RequestBody FoundItem updatedItem) {

        Optional<FoundItem> optionalItem = foundItemRepository.findById(id);

        if (optionalItem.isEmpty()) {
            throw new RuntimeException("Found item not found");
        }

        FoundItem item = optionalItem.get();

        item.setItemName(updatedItem.getItemName());
        item.setColor(updatedItem.getColor());
        item.setLocation(updatedItem.getLocation());
        item.setDate(updatedItem.getDate());
        item.setDescription(updatedItem.getDescription());

        return foundItemRepository.save(item);
    }

    @DeleteMapping("/found-items/{id}")
    public String deleteFoundItem(@PathVariable Integer id) {

        if (!foundItemRepository.existsById(id)) {
            throw new RuntimeException("Found item not found");
        }

        foundItemRepository.deleteById(id);

        return "Found item deleted successfully";
    }
}
