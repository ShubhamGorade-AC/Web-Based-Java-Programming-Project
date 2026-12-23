package com.sbproject.safejourney.service;


import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sbproject.safejourney.Exception.DuplicateResourceException;
import com.sbproject.safejourney.Exception.InvalidOperationException;
import com.sbproject.safejourney.Exception.ResourceNotFoundException;
import com.sbproject.safejourney.dto.LoginRequest;
import com.sbproject.safejourney.dto.RegisterRequest;
import com.sbproject.safejourney.entities.User;
import com.sbproject.safejourney.repo.Userrepository;
import com.sbproject.safejourney.security.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	
    private final Userrepository userRepository;
    private final PasswordEncoder passwordEncoder;//spring doesn't have this so in configuration class we added this with @Bean so we can use in Authservice as constructor injection
    private final JwtUtil jwtUtil; //constructor injection object of JwtUtil for token generation

    // REGISTER
    public String register(RegisterRequest request) {

        // check if email already exists only one email one time for register
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());

        if (existingUser.isPresent()) {
            throw new DuplicateResourceException("Email already registered");
        }
        
        // check if phone number already exists same like email
        if (userRepository.findByphoneNumber(request.getPhonenumber()).isPresent()) {
            throw new DuplicateResourceException("Phone number already registered");
        }

        // create user
        User user = User.builder()
                .userName(request.getName())
                .email(request.getEmail())
                .phoneNumber(request.getPhonenumber())
                .address(request.getAddress())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        
        userRepository.save(user);

        return "User registered successfully";
    }

    // LOGIN
    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        // check password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {  //checking by normal pass convert to hash and compare with hashed password matches or not
            throw new InvalidOperationException("Invalid password");
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}