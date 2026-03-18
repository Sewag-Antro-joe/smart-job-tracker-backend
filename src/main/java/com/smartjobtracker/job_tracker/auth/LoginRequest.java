package com.smartjobtracker.job_tracker.auth;


import lombok.Data;

@Data
public class LoginRequest {
private String email;
private String password;
}
