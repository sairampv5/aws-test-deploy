package com.example.BusBookingSystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PassengerDTO {
    @NotBlank(message = "Passenger name is required")
    private String name;

    @Min(value = 1, message = "Age must be valid")
    private int age;
}
