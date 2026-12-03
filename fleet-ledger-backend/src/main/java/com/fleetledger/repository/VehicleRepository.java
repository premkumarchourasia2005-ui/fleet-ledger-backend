package com.fleetledger.repository;
import com.fleetledger.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByOwnerId(Long ownerId);
    @Query("SELECT v FROM Vehicle v WHERE v.ownerId = :ownerId AND (" +
           "v.insuranceExpiry <= :threshold OR v.pucExpiry <= :threshold OR " +
           "v.fitnessExpiry <= :threshold OR v.permitExpiry <= :threshold)")
    List<Vehicle> findExpiringDocuments(Long ownerId, LocalDate threshold);
}