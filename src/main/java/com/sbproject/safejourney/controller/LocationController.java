package com.sbproject.safejourney.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sbproject.safejourney.dto.LocationRequest;
import com.sbproject.safejourney.service.LocationService;

@RestController
@RequestMapping("/location")
public class LocationController {

    @Autowired
    private LocationService service;

    @PostMapping("/save")
    public ResponseEntity<?> saveLocation(@RequestBody LocationRequest req) {
        return ResponseEntity.ok(service.saveLocation(req));
    }

    @GetMapping("/journey/{id}")
    public ResponseEntity<?> getLocations(@PathVariable Long id) {
        return ResponseEntity.ok(service.getLocationsByJourney(id));
    }

    @GetMapping("/latest/{id}")
    public ResponseEntity<?> getLatestLocation(@PathVariable Long id) {
        return ResponseEntity.ok(service.getLatestLocation(id));
    }
}