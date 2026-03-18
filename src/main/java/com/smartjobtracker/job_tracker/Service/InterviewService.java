package com.smartjobtracker.job_tracker.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smartjobtracker.job_tracker.Entity.Interview;
import com.smartjobtracker.job_tracker.Entity.JobApplication;
import com.smartjobtracker.job_tracker.Repository.InterviewRepository;
import com.smartjobtracker.job_tracker.Repository.JobApplicationRepository;
import com.smartjobtracker.job_tracker.dto.InterviewDTO;
import com.smartjobtracker.job_tracker.exception.ResourceNotFoundException;

@Service
public class InterviewService {
private final InterviewRepository interViewRepo;
private final JobApplicationRepository jobApplicationRepo;
public InterviewService(InterviewRepository interviewRepo,JobApplicationRepository jobApplicationRepo) {
	this.jobApplicationRepo=jobApplicationRepo;
	this.interViewRepo=interviewRepo;
}

private InterviewDTO mapToDTO(Interview interview) {
	InterviewDTO dto=new InterviewDTO();
	dto.setId(interview.getId());
	dto.setInterviewType(interview.getInterviewType());
	dto.setInterviewDate(interview.getInterviewDate());
	dto.setRoundNumber(interview.getRoundNumber());
	dto.setResult(interview.getResult());
	dto.setApplicationId(interview.getJobApplication().getId());
	return dto;
}
private Interview mapToEntity(InterviewDTO dto) {

    Interview interview = new Interview();

    interview.setInterviewType(dto.getInterviewType());
    interview.setInterviewDate(dto.getInterviewDate());
    interview.setRoundNumber(dto.getRoundNumber());
    interview.setResult(dto.getResult());
    interview.setInterviewerName(dto.getInterviewerName());

    JobApplication jobApplication = jobApplicationRepo
            .findById(dto.getApplicationId())
            .orElseThrow(() -> new ResourceNotFoundException("Job Application not found"));

    interview.setJobApplication(jobApplication);

    return interview;
}
public InterviewDTO createInterview(InterviewDTO dto) {
	Interview interview=mapToEntity(dto);
	Interview saved=interViewRepo.save(interview);
	
	return mapToDTO(saved);
}
public List<InterviewDTO> getAllInterviews(){
	return interViewRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
}

public InterviewDTO getInterviewById(UUID id) {
	Interview interview=interViewRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("interview not found"));
return mapToDTO(interview);
}
public void deleteInterview(UUID id) {
	Interview interview=interViewRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("interview not found"));
interViewRepo.delete(interview);
}

}
