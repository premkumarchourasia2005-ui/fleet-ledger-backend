package com.fleetledger.model;
import com.fleetledger.model.enums.TripStatus;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "trips")
@Data
public class Trip {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long vehicleId;
    private Long driverId;
    private String clientName;
    private String origin;
    private String destination;
    private BigDecimal freightAmount;
    private BigDecimal advanceReceived;
    private BigDecimal balanceDue;
    private Long startOdometer;
    private Long endOdometer;
    @Enumerated(EnumType.STRING)
    private TripStatus status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
}