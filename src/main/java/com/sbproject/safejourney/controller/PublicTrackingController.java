package com.sbproject.safejourney.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sbproject.safejourney.entities.Journey;
import com.sbproject.safejourney.entities.LocationHistory;
import com.sbproject.safejourney.repo.JourneyRepo;
import com.sbproject.safejourney.repo.LocationhistoryRepo;

@RestController
@RequestMapping("/public")
public class PublicTrackingController {

    @Autowired
    private JourneyRepo journeyRepo;

    @Autowired
    private LocationhistoryRepo locRepo;

    // 🔥 PUBLIC API (NO LOGIN)
    @GetMapping("/track/{token}")
    public ResponseEntity<?> getLatestLocation(@PathVariable String token) {

        Journey journey = journeyRepo.findByTrackingToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid tracking link"));

        LocationHistory latest = locRepo
                .findTopByJourneyOrderByRecordedAtDesc(journey)
                .orElseThrow(() -> new RuntimeException("No location found"));

        return ResponseEntity.ok(latest);
    }
}
