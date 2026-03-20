package com.example.BusBookingSystem.dto.requestdto;


import com.example.BusBookingSystem.model.Passenger;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDTO {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Bus ID is required")
    private Long busId;

    @NotNull
    @Min(value = 1, message = "atleast one seat needs to be booked")
    private Integer seatsBooked;

    @NotEmpty(message = "Passenger list cannot be empty")
    private List<@Valid Passenger> passengers;
}
