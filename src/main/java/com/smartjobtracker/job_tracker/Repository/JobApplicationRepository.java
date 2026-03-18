package com.smartjobtracker.job_tracker.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartjobtracker.job_tracker.Entity.JobApplication;

public interface JobApplicationRepository  extends JpaRepository<JobApplication, UUID> {

}
