package com.sbproject.safejourney.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sbproject.safejourney.service.EmailService;

@RestController
@RequestMapping("/api")
public class Emailcontroller {
	@Autowired
	private EmailService emailService;

	@GetMapping("/test-email")
	public String testEmail() {
	    emailService.sendEmail(
	        "yourpersonalmail@gmail.com", 
	        "Test Email",
	        "Hello! Email is working 🚀"
	    );
	    return "Email Sent!";
	}
}
