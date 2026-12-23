package com.sbproject.safejourney.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sbproject.safejourney.entities.EmergencyContact;
import com.sbproject.safejourney.entities.User;

@Repository
public interface EmergencycontactRepo extends JpaRepository<EmergencyContact,Long>{

	List<EmergencyContact> findByUser(User user);

	int countByUser(User user);

	boolean existsByUserAndPhoneNumber(User user, String phoneNumber);

	boolean existsByUserAndEmail(User user, String email);

}
