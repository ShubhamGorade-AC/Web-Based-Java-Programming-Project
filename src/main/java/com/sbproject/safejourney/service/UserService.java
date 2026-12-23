package com.sbproject.safejourney.service;

import com.sbproject.safejourney.dto.Userupdaterequest;
import com.sbproject.safejourney.entities.User;

public interface UserService {
	 User getUserDetails(User user);
	 User updateUserDetails(User user, Userupdaterequest request);
}
