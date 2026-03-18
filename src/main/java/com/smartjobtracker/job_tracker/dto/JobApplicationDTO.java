package com.smartjobtracker.job_tracker.dto;

import java.time.LocalDate;
import java.util.UUID;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class JobApplicationDTO {
	   private UUID id;
	    private String jobRole;
	    private String jobType;
	    private String salaryRange;
	    private LocalDate appliedDate;
	    private String status;
	    private String jobLink;
	    private String notes;

	    private UUID userId;
	    private UUID companyId;
}
