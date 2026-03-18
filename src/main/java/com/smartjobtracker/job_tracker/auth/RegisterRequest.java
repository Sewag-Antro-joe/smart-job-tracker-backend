package com.smartjobtracker.job_tracker.auth;


import lombok.Data;

@Data
public class RegisterRequest {
private String name;
private String password;
private String email;
}
