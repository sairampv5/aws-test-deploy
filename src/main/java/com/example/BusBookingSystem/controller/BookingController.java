package com.example.BusBookingSystem.controller;

import com.example.BusBookingSystem.dto.requestdto.BookingRequestDTO;
import com.example.BusBookingSystem.dto.responsedto.BookingResponseDTO;
import com.example.BusBookingSystem.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    //Book Ticket
    @PostMapping
    public BookingResponseDTO bookTicket(@Valid @RequestBody BookingRequestDTO request) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName(); // Get logged-in username
        return bookingService.bookTicket(request, username);
    }

    //Cancel Ticket
    @DeleteMapping("/{id}")
    public String cancelBooking(@PathVariable Long id) {

        Authentication auth = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String username = auth.getName();
        bookingService.cancelBooking(id, username);

        return "Booking cancelled successfully";
    }

    //Get Booking History
    @GetMapping
    public List<BookingResponseDTO> getMyBookings() {

        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String username = authentication.getName();

        return bookingService.getBookingsByUsername(username);
    }
}
