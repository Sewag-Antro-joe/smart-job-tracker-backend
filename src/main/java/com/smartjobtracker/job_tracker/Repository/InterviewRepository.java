package com.smartjobtracker.job_tracker.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartjobtracker.job_tracker.Entity.Interview;

public interface InterviewRepository  extends JpaRepository<Interview, UUID> {

}
