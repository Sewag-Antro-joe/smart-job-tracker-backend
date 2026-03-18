package com.smartjobtracker.job_tracker.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smartjobtracker.job_tracker.Entity.Company;
import com.smartjobtracker.job_tracker.Entity.JobApplication;
import com.smartjobtracker.job_tracker.Entity.User;
import com.smartjobtracker.job_tracker.Repository.CompanyRepository;
import com.smartjobtracker.job_tracker.Repository.JobApplicationRepository;
import com.smartjobtracker.job_tracker.Repository.UserRepository;
import com.smartjobtracker.job_tracker.dto.JobApplicationDTO;
import com.smartjobtracker.job_tracker.exception.ResourceNotFoundException;

@Service
public class JobApplicationService {
private final JobApplicationRepository JobApplicationRepo;
private final UserRepository userRepo;
private final CompanyRepository companyRepo;

public JobApplicationService (JobApplicationRepository JobApplicationRepo,UserRepository userRepo,CompanyRepository companyRepo) {
		this.JobApplicationRepo =JobApplicationRepo;
		this.userRepo= userRepo;
		this.companyRepo =companyRepo;
}
private JobApplicationDTO mapToDTO(JobApplication job) {
	JobApplicationDTO dto=new JobApplicationDTO();
	dto.setId(job.getId());
	dto.setJobRole(job.getJobRole());
	dto.setJobType(job.getJobType());
	dto.setSalaryRange(job.getSalaryRange());
	dto.setAppliedDate(job.getAppliedDate());
	dto.setJobLink(job.getJobLink());
	dto.setNotes(job.getNotes());
	dto.setStatus(job.getStatus());
	
	dto.setUserId(job.getUser().getId());
	dto.setCompanyId(job.getCompany().getId());
return dto;
}
private JobApplication mapTiEntity(JobApplicationDTO dto) {
	JobApplication job=new JobApplication();
	job.setJobRole(dto.getJobRole());
	job.setJobType(dto.getJobType());
	job.setSalaryRange(dto.getSalaryRange());
	job.setAppliedDate(dto.getAppliedDate());
	job.setNotes(dto.getNotes());
	job.setStatus(dto.getStatus());
	
	User user=userRepo.findAllById(dto.getUserId()).orElseThrow(()->new ResourceNotFoundException("user not found"));
	Company company=companyRepo.findById(dto.getCompanyId()).orElseThrow(()->new ResourceNotFoundException("Company not found"));
	job.setUser(user);
	job.setCompany(company);
	return job;
}
public JobApplicationDTO  create(JobApplicationDTO dto) {
	JobApplication job=mapTiEntity(dto);
	JobApplication saved=JobApplicationRepo.save(job);
	
	return mapToDTO(saved);
}


public List<JobApplicationDTO> getAll(){
	return JobApplicationRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
}
public JobApplicationDTO update(UUID id, JobApplicationDTO dto) {

    JobApplication application = JobApplicationRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Application not found"));

   
    application.setStatus(dto.getStatus());

    JobApplicationRepo.save(application);

    dto.setId(application.getId());
    return dto;
}
public JobApplicationDTO getById(UUID id) {
	JobApplication job=JobApplicationRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Application not found"));
return mapToDTO(job);
}

public void delete(UUID id) {
	JobApplication job=JobApplicationRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Application not found"));

	JobApplicationRepo.delete(job);
}
}




