package com.sbproject.safejourney.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LocationRequest {
	@NotNull
	private Long journeyId;
	@NotNull
	private Double latitude;
	@NotNull
	private Double longitude;
	
}
