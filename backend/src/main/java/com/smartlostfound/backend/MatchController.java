package com.smartlostfound.backend;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MatchController {

    @PostMapping("/match")
    public String matchItems(@RequestBody MatchRequest request) {

        LostItem lost = request.getLostItem();
        FoundItem found = request.getFoundItem();

        int score = 0;

        if(lost.getItemName() != null &&
        found.getItemName() != null &&
        lost.getItemName().equalsIgnoreCase(found.getItemName())) {
        score += 40;
        }

        if (lost.getColor() != null && 
        found.getColor() != null && 
        lost.getColor().equalsIgnoreCase(found.getColor())) {
            score += 30;
        }

        if (lost.getLocation() != null && 
        found.getLocation() != null &&
        lost.getLocation().equalsIgnoreCase(found.getLocation())) {
            score += 30;
        }

        if (score >= 70) {
            return "Possible Match Found! Match Score: " + score + "%";
        }

        return "No strong match. Match Score: " + score + "%";
    }
}