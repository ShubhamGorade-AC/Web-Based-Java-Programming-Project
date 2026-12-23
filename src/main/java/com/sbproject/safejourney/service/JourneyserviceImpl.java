package com.sbproject.safejourney.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sbproject.safejourney.Exception.InvalidOperationException;
import com.sbproject.safejourney.Exception.ResourceNotFoundException;
import com.sbproject.safejourney.entities.Journey;
import com.sbproject.safejourney.entities.Journeystatus;
import com.sbproject.safejourney.entities.User;
import com.sbproject.safejourney.repo.JourneyRepo;

@Service
public class JourneyserviceImpl implements Journeyservice {

    @Autowired
    private JourneyRepo repo;

    // 🔥 START JOURNEY
    @Override
    public Journey startJourney(User user) {

        Journey obj = new Journey();
        obj.setUser(user);
        obj.setTrackingToken(UUID.randomUUID().toString());

        // ❗ No need to set status manually if @PrePersist exists

        return repo.save(obj);
    }

    // 🔥 STOP JOURNEY
    @Override
    public Journey stopJourney(Long journeyId) {

        Journey journey = repo.findById(journeyId)
                .orElseThrow(() -> new ResourceNotFoundException("Journey not found"));

        if (journey.getStatus() == Journeystatus.COMPLETED) {
            throw new InvalidOperationException("Journey already completed");
        }

        journey.setStatus(Journeystatus.COMPLETED);
        journey.setEndTime(LocalDateTime.now());

        return repo.save(journey);
    }
}