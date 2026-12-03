package com.fleetledger.model;
import com.fleetledger.model.enums.ExpenseCategory;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "expenses")
@Data
public class Expense {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long tripId;
    private Long vehicleId;
    private Long driverId;
    @Enumerated(EnumType.STRING)
    private ExpenseCategory category;
    private BigDecimal amount;
    private Double fuelLiters;
    private Long extractedOdometer;
    private String imageUrl;
    private Double gpsLat;
    private Double gpsLng;
    private LocalDateTime capturedAt;
    private Boolean isVerifiedByOwner;
}