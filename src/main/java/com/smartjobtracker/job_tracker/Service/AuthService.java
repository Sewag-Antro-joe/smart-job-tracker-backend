package com.smartjobtracker.job_tracker.Service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.smartjobtracker.job_tracker.Entity.User;
import com.smartjobtracker.job_tracker.Repository.UserRepository;
import com.smartjobtracker.job_tracker.auth.LoginRequest;
import com.smartjobtracker.job_tracker.auth.RegisterRequest;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String register(RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setCreatedDate(LocalDate.now());

        userRepository.save(user);

        return "User registered successfully";
    }

    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!request.getPassword().equals(user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return "Login Successful";
    }
}