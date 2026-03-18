package com.smartjobtracker.job_tracker.dto;

import java.time.LocalDate;
import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplicationHistoryDTO {
	  private UUID id;
	    private String status;
	    private LocalDate changedDate;

	    private UUID applicationId;
	    public ApplicationHistoryDTO() {}
}
