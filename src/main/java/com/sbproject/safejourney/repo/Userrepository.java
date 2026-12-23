package com.sbproject.safejourney.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sbproject.safejourney.entities.User;

@Repository
public interface Userrepository extends JpaRepository<User,Long> {
	Optional<User> findByEmail(String email);
	
	Optional<User> findByuserName(String name);

	Optional<User> findByphoneNumber(String phonenumber);
}
