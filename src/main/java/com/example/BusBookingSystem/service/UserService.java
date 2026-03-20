package com.example.BusBookingSystem.service;

import com.example.BusBookingSystem.dto.UserDTO;
import com.example.BusBookingSystem.model.User;

public interface UserService {
    User registerUser(UserDTO userDTO);
}
