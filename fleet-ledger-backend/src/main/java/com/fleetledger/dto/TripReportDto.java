package com.fleetledger.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;
@Data @AllArgsConstructor
public class TripReportDto {
    private Long tripId;
    private BigDecimal profit;
    private Double actualMileage;
    private boolean mileageAlert;
}