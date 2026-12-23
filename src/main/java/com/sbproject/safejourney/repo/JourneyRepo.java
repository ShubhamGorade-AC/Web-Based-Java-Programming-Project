package com.sbproject.safejourney.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sbproject.safejourney.entities.Journey;
@Repository
public interface JourneyRepo extends JpaRepository<Journey,Long>{
	Optional<Journey> findByTrackingToken(String token);
}
