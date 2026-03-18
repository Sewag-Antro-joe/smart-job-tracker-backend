package com.smartjobtracker.job_tracker.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartjobtracker.job_tracker.Entity.Company;

public interface CompanyRepository  extends JpaRepository<Company, UUID>{
List<Company> findByCompanyNameContaining(String name);

Optional<Company> findById(UUID id);
}
