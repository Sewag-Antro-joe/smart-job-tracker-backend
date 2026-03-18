package com.smartjobtracker.job_tracker.Entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
@Data
@Entity

public class User {
@Id
@GeneratedValue(strategy=GenerationType.UUID)
private UUID id;
private String name;
private String email;
private String password;
private LocalDate createdDate;

	
}
