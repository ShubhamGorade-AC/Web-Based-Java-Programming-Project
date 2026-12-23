package com.sbproject.safejourney.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
@NotBlank(message="username is required")
private String name;

@Email(message="Invalid email")
@NotBlank
private String email;

@Size(min=6,message="password must be at least 6 characters")
private String password;

@NotBlank(message="phone number is required")
@Size(min=10,max=10,message="phone number must be 10 digits")
private String phonenumber;

@NotBlank(message="Addrress is requires")
private String address;
}
