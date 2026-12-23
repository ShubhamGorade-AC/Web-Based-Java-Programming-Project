package com.sbproject.safejourney.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sbproject.safejourney.entities.Journey;
import com.sbproject.safejourney.entities.LocationHistory;

@Repository
public interface LocationhistoryRepo extends JpaRepository<LocationHistory,Long>{
	List<LocationHistory> findByJourney(Journey journey);
	Optional<LocationHistory> findTopByJourneyOrderByRecordedAtDesc(Journey journey);
}

