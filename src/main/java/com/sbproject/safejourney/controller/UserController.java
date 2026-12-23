package com.sbproject.safejourney.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sbproject.safejourney.dto.Userupdaterequest;
import com.sbproject.safejourney.entities.User;
import com.sbproject.safejourney.repo.Userrepository;
import com.sbproject.safejourney.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private Userrepository userRepository;

    // 🔐 Get logged-in user
    private User getLoggedInUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✅ GET user details (About page)
    @GetMapping("/me")
    public ResponseEntity<?> getUserDetails() {
        User user = getLoggedInUser();
        return ResponseEntity.ok(userService.getUserDetails(user));
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateUser(@RequestBody Userupdaterequest req) {

        User user = getLoggedInUser();

        user.setUserName(req.getUserName());
        user.setPhoneNumber(req.getPhoneNumber());
        user.setAddress(req.getAddress());

        userRepository.save(user);

        return ResponseEntity.ok(user);
    }
}