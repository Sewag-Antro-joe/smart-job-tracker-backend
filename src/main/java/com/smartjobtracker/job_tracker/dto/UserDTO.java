package com.smartjobtracker.job_tracker.dto;

import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {
	 private UUID id;
	    private String name;
	    private String email;

}
