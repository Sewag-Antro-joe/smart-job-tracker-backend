package com.smartjobtracker.job_tracker.dto;

import java.time.LocalDate;
import java.util.UUID;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class NotificationDTO {
	 private UUID id;
	    private String message;
	    private LocalDate reminderDate;
	    private String type;

	    private UUID userId;

}
