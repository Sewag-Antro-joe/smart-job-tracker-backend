package com.smartjobtracker.job_tracker.dto;

import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanyDTO {
	  private UUID id;
	    private String companyName;
	    private String location;
	    private String website;
	    private String industry;

}
