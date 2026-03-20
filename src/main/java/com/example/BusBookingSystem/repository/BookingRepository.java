package com.example.BusBookingSystem.repository;

import com.example.BusBookingSystem.model.Booking;
import com.example.BusBookingSystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
}
