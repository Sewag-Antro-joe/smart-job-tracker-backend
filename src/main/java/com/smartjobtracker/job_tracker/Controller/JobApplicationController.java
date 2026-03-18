package com.smartjobtracker.job_tracker.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartjobtracker.job_tracker.Entity.JobApplication;
import com.smartjobtracker.job_tracker.Service.JobApplicationService;
import com.smartjobtracker.job_tracker.dto.JobApplicationDTO;

@RestController
@RequestMapping("/application")
public class JobApplicationController{
	
	private final JobApplicationService JobApplicationService;
  
	
	public JobApplicationController(JobApplicationService JobApplicationService){
		this.JobApplicationService=JobApplicationService;
	}	
	@PostMapping	
	public JobApplicationDTO create(@RequestBody JobApplicationDTO dto)	{
	       return JobApplicationService.create(dto);
	}
	
	
	@GetMapping
	public List<JobApplicationDTO> getAll(){
		return JobApplicationService.getAll();
	}
	@GetMapping("/{id}")
	public JobApplicationDTO getById(@PathVariable UUID id) {
		return JobApplicationService.getById(id);
	}
	@PutMapping("/{id}")
	public JobApplicationDTO update(@PathVariable UUID id, @RequestBody JobApplicationDTO dto) {
	    return JobApplicationService.update(id, dto);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable UUID id) {
		JobApplicationService.delete(id);
	}
}

