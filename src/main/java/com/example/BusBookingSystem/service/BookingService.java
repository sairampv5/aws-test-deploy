package com.example.BusBookingSystem.service;

import com.example.BusBookingSystem.dto.requestdto.BookingRequestDTO;
import com.example.BusBookingSystem.dto.responsedto.BookingResponseDTO;

import java.util.List;

public interface BookingService {
    BookingResponseDTO bookTicket(BookingRequestDTO request, String username);

    void cancelBooking(Long bookingId, String username);

    List<BookingResponseDTO> getBookingsByUsername(String username);
}
