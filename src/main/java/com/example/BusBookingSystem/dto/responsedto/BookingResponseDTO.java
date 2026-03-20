package com.example.BusBookingSystem.dto.responsedto;

import com.example.BusBookingSystem.dto.PassengerDTO;
import com.example.BusBookingSystem.model.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDTO {

    private Long bookingId;

    private String busName;
    private String busNumber;
    private String source;
    private String destination;

    private Integer seatsBooked;

    private BookingStatus status;

    private List<PassengerDTO> passengers;
}
