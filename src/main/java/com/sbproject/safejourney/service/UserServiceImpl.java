package com.sbproject.safejourney.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sbproject.safejourney.dto.Userupdaterequest;
import com.sbproject.safejourney.entities.User;
import com.sbproject.safejourney.repo.Userrepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private Userrepository userRepository;

    // 🔹 Get user details
    @Override
    public User getUserDetails(User user) {
        return userRepository.findById(user.getU_id())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // 🔹 Update user (NO password)
    @Override
    public User updateUserDetails(User user, Userupdaterequest request) {

        User existingUser = userRepository.findById(user.getU_id())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ✅ Update only allowed fields
        existingUser.setUserName(request.getUserName());
        existingUser.setPhoneNumber(request.getPhoneNumber());
        existingUser.setAddress(request.getAddress());


        return userRepository.save(existingUser);
    }


}