package com.smartjobtracker.job_tracker.Entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Data
@Table(name="interviews")
public class Interview {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private LocalDate interviewDate;
    private String interviewType;
    private String interviewerName;
    private int roundNumber;
    private String result;
    
    @ManyToOne
     @JoinColumn(name="job_application_id")
    private  JobApplication jobApplication;
}