package com.fleetledger.model;
import com.fleetledger.model.enums.VehicleType;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "vehicles")
@Data
public class Vehicle {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long ownerId;
    @Column(unique = true, nullable = false)
    private String registrationNumber;
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;
    private Double expectedMileageKmpl;
    private LocalDate insuranceExpiry;
    private LocalDate pucExpiry;
    private LocalDate fitnessExpiry;
    private LocalDate permitExpiry;
}