package com.sbproject.safejourney.service;

import java.util.List;

import com.sbproject.safejourney.dto.UserEmergencyContactsRequest;
import com.sbproject.safejourney.entities.EmergencyContact;
import com.sbproject.safejourney.entities.User;

public interface EmergencyContactServiceinter {
	EmergencyContact addEmergencyContacts(UserEmergencyContactsRequest request,User user);
	List<EmergencyContact> getEmergencyContacts(User user);
	  EmergencyContact updateEmergencyContact(Long id, UserEmergencyContactsRequest request, User user);
	void deleteEmergencyContact(Long id,User user);
}