package com.sbproject.safejourney.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sbproject.safejourney.dto.LoginRequest;
import com.sbproject.safejourney.dto.RegisterRequest;
import com.sbproject.safejourney.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/api/auth")
@RestController
@RequiredArgsConstructor
public class AuthController {
	
	private final AuthService authService;
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest req){
		String s=authService.register(req);
		return ResponseEntity.ok(s);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@Valid @RequestBody LoginRequest req){	
		String s=authService.login(req);
		return ResponseEntity.ok(s);
	}
	
	
	
}
