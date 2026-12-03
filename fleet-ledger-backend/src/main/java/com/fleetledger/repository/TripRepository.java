package com.fleetledger.repository;
import com.fleetledger.model.Trip;
import com.fleetledger.dto.LedgerDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {
    @Query("SELECT new com.fleetledger.dto.LedgerDto(t.clientName, SUM(t.balanceDue)) " +
           "FROM Trip t WHERE t.status != 'PAID' GROUP BY t.clientName")
    List<LedgerDto> getPartyUdhaarLedger();
}