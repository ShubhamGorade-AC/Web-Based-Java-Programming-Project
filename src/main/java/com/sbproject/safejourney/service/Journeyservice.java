package com.sbproject.safejourney.service;

import com.sbproject.safejourney.entities.Journey;
import com.sbproject.safejourney.entities.User;

public interface Journeyservice {
	Journey startJourney(User user);

	Journey stopJourney(Long journeyId);

}
