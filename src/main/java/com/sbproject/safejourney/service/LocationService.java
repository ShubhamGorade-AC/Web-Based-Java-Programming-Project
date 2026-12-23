package com.sbproject.safejourney.service;

import java.util.List;

import com.sbproject.safejourney.dto.LocationRequest;
import com.sbproject.safejourney.entities.LocationHistory;

public interface LocationService {
	LocationHistory saveLocation(LocationRequest req);
	List<LocationHistory> getLocationsByJourney(Long journeyid);
	LocationHistory getLatestLocation(Long journeyId);
}
