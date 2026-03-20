package com.example.BusBookingSystem.service;

import com.example.BusBookingSystem.dto.UserDTO;
import com.example.BusBookingSystem.exception.UserAlreadyExistsException;
import com.example.BusBookingSystem.model.Role;
import com.example.BusBookingSystem.model.User;
import com.example.BusBookingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User registerUser(UserDTO userDTO) {
        if (userRepository.existsByUsername(userDTO.getUsername())) {
            throw new UserAlreadyExistsException("Username already exists");
        }

        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setRole(Role.ROLE_USER);

        return userRepository.save(user);
    }
}
