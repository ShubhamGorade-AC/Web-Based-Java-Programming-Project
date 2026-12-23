package com.sbproject.safejourney.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Userupdaterequest {
	    @NotBlank
	    private String userName;
	    @NotBlank
	    private String phoneNumber;
	    private String address;
}
	
	
	

