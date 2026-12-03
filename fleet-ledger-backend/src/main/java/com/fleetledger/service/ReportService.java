package com.fleetledger.service;
import com.fleetledger.dto.LedgerDto;
import com.fleetledger.dto.TripReportDto;
import com.fleetledger.model.Expense;
import com.fleetledger.model.Trip;
import com.fleetledger.model.Vehicle;
import com.fleetledger.repository.ExpenseRepository;
import com.fleetledger.repository.TripRepository;
import com.fleetledger.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {
    private final TripRepository tripRepository;
    private final ExpenseRepository expenseRepository;
    private final VehicleRepository vehicleRepository;

    public TripReportDto getTripAnalytics(Long tripId) {
        Trip trip = tripRepository.findById(tripId).orElseThrow();
        List<Expense> expenses = expenseRepository.findByTripId(tripId);
        
        BigDecimal totalExpense = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
                
        BigDecimal profit = trip.getFreightAmount().subtract(totalExpense);
        
        Vehicle vehicle = vehicleRepository.findById(trip.getVehicleId()).orElseThrow();
        Double totalDiesel = expenseRepository.getTotalDieselLitersForTrip(tripId);
        
        boolean mileageAlert = false;
        Double actualMileage = 0.0;
        
        if (trip.getEndOdometer() != null && totalDiesel != null && totalDiesel > 0) {
            Long distance = trip.getEndOdometer() - trip.getStartOdometer();
            actualMileage = distance / totalDiesel;
            mileageAlert = actualMileage < (vehicle.getExpectedMileageKmpl() * 0.85);
        }
        
        return new TripReportDto(tripId, profit, actualMileage, mileageAlert);
    }

    public List<LedgerDto> getPartyUdhaarLedger() {
        return tripRepository.getPartyUdhaarLedger();
    }
}