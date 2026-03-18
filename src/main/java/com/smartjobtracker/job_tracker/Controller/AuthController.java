package com.smartjobtracker.job_tracker.Controller;

import org.springframework.web.bind.annotation.*;

import com.smartjobtracker.job_tracker.Service.AuthService;
import com.smartjobtracker.job_tracker.auth.LoginRequest;
import com.smartjobtracker.job_tracker.auth.RegisterRequest;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}