package com.sbproject.safejourney.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.sbproject.safejourney.entities.EmergencyContact;
import com.sbproject.safejourney.entities.User;
import com.sbproject.safejourney.repo.EmergencycontactRepo;
import com.sbproject.safejourney.repo.Userrepository;
import com.sbproject.safejourney.service.EmailService;

@RestController
@RequestMapping("/alert")
public class EmergencyAlertController {

    @Autowired
    private EmailService emailService;

    @Autowired
    private Userrepository userRepo;

    @Autowired
    private EmergencycontactRepo contactRepo;

    // 🔥 GET LOGGED-IN USER (JWT)
    private User getLoggedInUser() {

        Object principal = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        // ✅ SAFE CASTING (important fix)
        String email;

        if (principal instanceof String) {
            email = (String) principal;
        } else {
            email = principal.toString();
        }

        return userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // 🚨 SOS API
    @PostMapping("/sos")
    public ResponseEntity<?> sendSOS(@RequestParam double lat,
                                     @RequestParam double lon) {

        // ✅ Always logged-in user
        User user = getLoggedInUser();

        System.out.println("👤 Logged-in user: " + user.getEmail());

        String link = "https://www.google.com/maps?q=" + lat + "," + lon;

        String message = "🚨 SOS ALERT!\n\n"
                + user.getUserName() + " is in danger! Help me!!!\n\n"
                + "Live Location:\n" + link;

        // ✅ ALWAYS fetch fresh contacts
        List<EmergencyContact> contacts = contactRepo.findByUser(user);

        System.out.println("📋 Total contacts: " + contacts.size());

        if (contacts.isEmpty()) {
            return ResponseEntity.badRequest().body("No emergency contacts found");
        }

        for (EmergencyContact c : contacts) {

            // 🔍 DEBUG EMAIL
            System.out.println("📧 Sending to: " + c.getEmail());

            try {
                emailService.sendEmail(
                        c.getEmail(),
                        "🚨 SOS ALERT",
                        message
                );
            } catch (Exception e) {
                System.out.println("❌ Failed to send email to: " + c.getEmail());
                e.printStackTrace();
            }
        }

        return ResponseEntity.ok("SOS sent successfully");
    }
}