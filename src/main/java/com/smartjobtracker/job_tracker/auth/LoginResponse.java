package com.smartjobtracker.job_tracker.auth;


import lombok.Data;

@Data
public class LoginResponse {
 private String token;
 
 public  LoginResponse(String token) {
	 this.token=token;
 }
 
 
}
