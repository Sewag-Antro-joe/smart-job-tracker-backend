package com.smartjobtracker.job_tracker.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartjobtracker.job_tracker.Entity.User;
import com.smartjobtracker.job_tracker.dto.UserDTO;

public interface UserRepository  extends JpaRepository<User, UUID>{
Optional<User> findByEmail(String email);
Optional<User> findAllById(UUID id);

}
