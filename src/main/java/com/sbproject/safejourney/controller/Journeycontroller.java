package com.sbproject.safejourney.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.sbproject.safejourney.Exception.ResourceNotFoundException;
import com.sbproject.safejourney.entities.Journey;
import com.sbproject.safejourney.entities.User;
import com.sbproject.safejourney.repo.Userrepository;
import com.sbproject.safejourney.service.Journeyservice;

@RestController
@RequestMapping("/journey")
public class Journeycontroller {

    @Autowired
    private Journeyservice journeyService;

    @Autowired
    private Userrepository userrepo;

    // 🔥 GET LOGGED-IN USER FROM JWT
    private User getLoggedInUser() {
        String email = (String) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        return userrepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    // 🚀 START JOURNEY → RETURN id + trackingToken
    @PostMapping("/start")
    public ResponseEntity<?> startJourney() {

        User user = getLoggedInUser();

        Journey journey = journeyService.startJourney(user);

        // 🔥 RETURN BOTH VALUES
        return ResponseEntity.ok(
                Map.of(
                        "id", journey.getId(),
                        "trackingToken", journey.getTrackingToken()
                )
        );
    }

    // 🛑 STOP JOURNEY (WITH SECURITY CHECK)
    @PostMapping("/stop/{id}")
    public ResponseEntity<?> stopJourney(@PathVariable Long id) {

        User user = getLoggedInUser();

        Journey journey = journeyService.stopJourney(id);

        // 🔒 Ensure same user
        if (journey.getUser().getU_id() != user.getU_id()) {
            throw new RuntimeException("Unauthorized ❌");
        }

        return ResponseEntity.ok(journey);
    }
}