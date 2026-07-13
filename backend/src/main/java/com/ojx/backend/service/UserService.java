package com.ojx.backend.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ojx.backend.dto.RegisterRequest;
import com.ojx.backend.dto.RegisterResponse;
import com.ojx.backend.entity.User;
import com.ojx.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public RegisterResponse registerUser(RegisterRequest request) {

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            return new RegisterResponse("Email already exists.");
        }

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());

       
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Default values
        user.setRole("USER");
        user.setRating(0);
        user.setCurrentStreak(0);
        user.setLongestStreak(0);

        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);

        return new RegisterResponse("User registered successfully.");
    }
}
