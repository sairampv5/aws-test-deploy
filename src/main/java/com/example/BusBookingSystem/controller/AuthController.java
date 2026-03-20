package com.example.BusBookingSystem.controller;

import com.example.BusBookingSystem.dto.UserDTO;
import com.example.BusBookingSystem.model.User;
import com.example.BusBookingSystem.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@Valid @RequestBody UserDTO userDTO) {
        return userService.registerUser(userDTO);
    }
}
