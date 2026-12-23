package com.sbproject.safejourney.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sbproject.safejourney.Exception.DuplicateResourceException;
import com.sbproject.safejourney.Exception.LimitExceededException;
import com.sbproject.safejourney.Exception.ResourceNotFoundException;
import com.sbproject.safejourney.Exception.UnauthorizedException;
import com.sbproject.safejourney.dto.UserEmergencyContactsRequest;
import com.sbproject.safejourney.entities.EmergencyContact;
import com.sbproject.safejourney.entities.User;
import com.sbproject.safejourney.repo.EmergencycontactRepo;

@Service
public class EmergencyContactServiceImpl implements EmergencyContactServiceinter {

    @Autowired
    private EmergencycontactRepo repo;

    // 🔥 ADD CONTACT
    @Override
    public EmergencyContact addEmergencyContacts(UserEmergencyContactsRequest request, User user) {

        int count = repo.countByUser(user);

        if (count >= 3) {
            throw new LimitExceededException("Maximum 3 emergency contacts allowed");
        }

        if (repo.existsByUserAndPhoneNumber(user, request.getPhoneNumber())) {
            throw new DuplicateResourceException("Phone number already exists");
        }

        if (repo.existsByUserAndEmail(user, request.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        EmergencyContact obj = new EmergencyContact();
        obj.setEmail(request.getEmail());
        obj.setName(request.getName());
        obj.setPhoneNumber(request.getPhoneNumber());
        obj.setRelationship(request.getRelationship());
        obj.setUser(user);

        return repo.save(obj);
    }

    // 🔥 GET CONTACTS
    @Override
    public List<EmergencyContact> getEmergencyContacts(User user) {
        return repo.findByUser(user);
    }

    // 🔥 UPDATE CONTACT
    @Override
    public EmergencyContact updateEmergencyContact(Long id, UserEmergencyContactsRequest request, User user) {

        EmergencyContact contact = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found"));

        // 🔐 Ownership check
        if (contact.getUser().getU_id() != user.getU_id()) {
            throw new UnauthorizedException("Unauthorized access");
        }

        // 🔁 Duplicate phone check
        if (!contact.getPhoneNumber().equals(request.getPhoneNumber()) &&
                repo.existsByUserAndPhoneNumber(user, request.getPhoneNumber())) {
            throw new DuplicateResourceException("Phone number already exists");
        }

        // 🔁 Duplicate email check
        if (!contact.getEmail().equals(request.getEmail()) &&
                repo.existsByUserAndEmail(user, request.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        // ✏️ Update fields
        contact.setName(request.getName());
        contact.setPhoneNumber(request.getPhoneNumber());
        contact.setEmail(request.getEmail());
        contact.setRelationship(request.getRelationship());

        return repo.save(contact);
    }

    // 🔥 DELETE CONTACT
    @Override
    public void deleteEmergencyContact(Long id, User user) {

        EmergencyContact contact = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact not found"));

        if (contact.getUser().getU_id() != user.getU_id()) {
            throw new UnauthorizedException("Unauthorized access");
        }

        repo.delete(contact);
    }
}