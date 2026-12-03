package com.fleetledger.repository;
import com.fleetledger.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByTripId(Long tripId);
    @Query("SELECT SUM(e.fuelLiters) FROM Expense e WHERE e.tripId = :tripId AND e.category = 'DIESEL'")
    Double getTotalDieselLitersForTrip(Long tripId);
}