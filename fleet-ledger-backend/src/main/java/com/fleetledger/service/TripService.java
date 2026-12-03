package com.fleetledger.service;
import com.fleetledger.model.Trip;
import com.fleetledger.model.enums.TripStatus;
import com.fleetledger.repository.TripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TripService {
    private final TripRepository tripRepository;
    
    @Transactional
    public Trip completeTrip(Long tripId, Long endOdometer) {
        Trip trip = tripRepository.findById(tripId).orElseThrow();
        trip.setEndOdometer(endOdometer);
        trip.setEndDate(LocalDateTime.now());
        trip.setStatus(TripStatus.COMPLETED);
        
        if (trip.getAdvanceReceived() != null && trip.getFreightAmount() != null) {
            trip.setBalanceDue(trip.getFreightAmount().subtract(trip.getAdvanceReceived()));
        }
        return tripRepository.save(trip);
    }
}