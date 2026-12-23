package com.sbproject.safejourney.service;

import java.time.LocalDateTime;
import java.time.Duration;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sbproject.safejourney.Exception.InvalidOperationException;
import com.sbproject.safejourney.Exception.ResourceNotFoundException;
import com.sbproject.safejourney.dto.LocationRequest;
import com.sbproject.safejourney.entities.EmergencyContact;
import com.sbproject.safejourney.entities.Journey;
import com.sbproject.safejourney.entities.Journeystatus;
import com.sbproject.safejourney.entities.LocationHistory;
import com.sbproject.safejourney.entities.User;
import com.sbproject.safejourney.repo.JourneyRepo;
import com.sbproject.safejourney.repo.LocationhistoryRepo;

@Service
public class LocationServiceImpl implements LocationService {

    @Autowired
    private LocationhistoryRepo locrepo;

    @Autowired
    private JourneyRepo journeyRepo;

    @Autowired
    private EmailService emailService;

    @Override
    public LocationHistory saveLocation(LocationRequest req) {

        Journey journey = journeyRepo.findById(req.getJourneyId())
                .orElseThrow(() -> new ResourceNotFoundException("Journey not found"));

        if (journey.getStatus() != Journeystatus.STARTED) {
            throw new InvalidOperationException("Journey is not active");
        }

        // 📍 Save location
        LocationHistory obj = new LocationHistory();
        obj.setJourney(journey);
        obj.setLatitude(req.getLatitude());
        obj.setLongitude(req.getLongitude());

        LocationHistory saved = locrepo.save(obj);

        // 🚨 Send email only once every 2 minutes
        if (shouldSendAlert(journey)) {

            // ✅ Update FIRST (prevents duplicate emails)
            journey.setLastAlertTime(LocalDateTime.now());
            journeyRepo.save(journey);

            // ✅ Then send email
            sendAlert(journey.getUser(), req);
        }

        return saved;
    }

    // ⏱️ Check 2-minute gap
    private boolean shouldSendAlert(Journey journey) {

        if (journey.getLastAlertTime() == null) {
            return true; // first email
        }

        long seconds = Duration.between(
                journey.getLastAlertTime(),
                LocalDateTime.now()
        ).getSeconds();

        return seconds >= 120; // 2 minutes
    }

    // 📧 Send email to all contacts
    private void sendAlert(User user, LocationRequest req) {

        String link = "https://www.google.com/maps?q="
                + req.getLatitude() + "," + req.getLongitude();

        String message = "🚨 Emergency Alert!\n\n"
                + user.getUserName() + " is currently travelling.\n\n"
                + "Live Location:\n" + link;

        List<EmergencyContact> contacts = user.getEmergencyContacts();

        for (EmergencyContact c : contacts) {
            emailService.sendEmail(
                    c.getEmail(),
                    "Emergency Alert",
                    message
            );
        }
    }

    @Override
    public List<LocationHistory> getLocationsByJourney(Long journeyid) {

        Journey journey = journeyRepo.findById(journeyid)
                .orElseThrow(() -> new ResourceNotFoundException("Journey not found"));

        return locrepo.findByJourney(journey);
    }

    @Override
    public LocationHistory getLatestLocation(Long journeyId) {

        Journey journey = journeyRepo.findById(journeyId)
                .orElseThrow(() -> new ResourceNotFoundException("Journey not found"));

        return locrepo
                .findTopByJourneyOrderByRecordedAtDesc(journey)
                .orElseThrow(() -> new ResourceNotFoundException("No location found"));
    }
}