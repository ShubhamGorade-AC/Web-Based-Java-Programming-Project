package com.sbproject.safejourney.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.sbproject.safejourney.Exception.ResourceNotFoundException;
import com.sbproject.safejourney.dto.UserEmergencyContactsRequest;
import com.sbproject.safejourney.entities.EmergencyContact;
import com.sbproject.safejourney.entities.User;
import com.sbproject.safejourney.repo.Userrepository;
import com.sbproject.safejourney.service.EmergencyContactServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Emergency")
public class EmergencyContactController {

    @Autowired
    EmergencyContactServiceImpl service;

    @Autowired
    private Userrepository userRepository;

    // ✅ FIX: Get logged-in user instead of hardcoded user
    private User getLoggedInUser() {

        Object principal = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        String email = principal.toString();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // 🔥 ADD CONTACT
    @PostMapping("/details")
    public ResponseEntity<?> addEmergency(@Valid @RequestBody UserEmergencyContactsRequest req) {

        User user = getLoggedInUser();   // ✅ FIXED

        return ResponseEntity.ok(service.addEmergencyContacts(req, user));
    }

    // 🔥 GET ALL CONTACTS
    @GetMapping("/getAll")
    public ResponseEntity<?> getAllContacts() {

        User user = getLoggedInUser();   // ✅ FIXED

        List<EmergencyContact> contacts = service.getEmergencyContacts(user);
        return ResponseEntity.ok(contacts);
    }

    // 🔥 UPDATE CONTACT
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateContact(
            @PathVariable Long id,
            @Valid @RequestBody UserEmergencyContactsRequest req) {

        User user = getLoggedInUser();   // ✅ FIXED

        EmergencyContact updated = service.updateEmergencyContact(id, req, user);
        return ResponseEntity.ok(updated);
    }

    // 🔥 DELETE CONTACT
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteContact(@PathVariable Long id) {

        User user = getLoggedInUser();   // ✅ FIXED

        service.deleteEmergencyContact(id, user);

        return ResponseEntity.ok("Contact deleted successfully");
    }
}