package com.smartjobtracker.job_tracker.dto;

import java.time.LocalDate;
import java.util.UUID;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Data
public class InterviewDTO {
	private UUID id;
    private LocalDate interviewDate;
    private String interviewType;
    private String interviewerName;
    private int roundNumber;
    private String result;

    private UUID applicationId;
}
