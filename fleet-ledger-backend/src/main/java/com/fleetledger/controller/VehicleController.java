package com.fleetledger.controller;
import com.fleetledger.model.Vehicle;
import com.fleetledger.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    private final VehicleRepository vehicleRepository;
    @GetMapping("/expiring-soon/{ownerId}")
    public ResponseEntity<List<Vehicle>> getExpiringVehicles(@PathVariable Long ownerId) {
        return ResponseEntity.ok(vehicleRepository.findExpiringDocuments(ownerId, LocalDate.now().plusDays(15)));
    }
}