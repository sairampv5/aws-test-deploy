package com.example.BusBookingSystem.repository;

import com.example.BusBookingSystem.model.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BusRepository extends JpaRepository<Bus, Long> {
    List<Bus> findBySourceAndDestination(String source, String destination);
    @Query("SELECT b FROM Bus b WHERE b.availableSeats > 0")
    List<Bus> findAvailableBuses();
}
