package com.sbproject.safejourney.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserEmergencyContactsRequest {
	@NotBlank(message="name is required")
	private String name;
	
	@NotBlank(message="phone number is required")
	@Size(min=10,max=10,message="phone number must be 10 digits")
	private String phoneNumber;
	
	@Email(message="Invalid email")
	@NotBlank
	private String email;
	@NotBlank
	private String relationship;
}

