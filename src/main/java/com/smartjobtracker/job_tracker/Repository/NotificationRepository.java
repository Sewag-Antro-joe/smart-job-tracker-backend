package com.smartjobtracker.job_tracker.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartjobtracker.job_tracker.Entity.Notification;

public interface NotificationRepository  extends JpaRepository<Notification,UUID>{

}
