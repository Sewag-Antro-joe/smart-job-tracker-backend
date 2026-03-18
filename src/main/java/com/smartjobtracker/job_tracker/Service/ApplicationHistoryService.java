package com.smartjobtracker.job_tracker.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smartjobtracker.job_tracker.Entity.ApplicationHistory;
import com.smartjobtracker.job_tracker.Entity.JobApplication;
import com.smartjobtracker.job_tracker.Repository.ApplicationHistoryRepository;
import com.smartjobtracker.job_tracker.Repository.JobApplicationRepository;
import com.smartjobtracker.job_tracker.dto.ApplicationHistoryDTO;
import com.smartjobtracker.job_tracker.exception.ResourceNotFoundException;

@Service
public class ApplicationHistoryService {
private final ApplicationHistoryRepository ApplicationHistoryRepo;
private final JobApplicationRepository JobApplicationRepo;

public ApplicationHistoryService(ApplicationHistoryRepository ApplicationHistoryRepo,JobApplicationRepository JobApplicationRepo){
	this.ApplicationHistoryRepo =ApplicationHistoryRepo;
	this.JobApplicationRepo =JobApplicationRepo;
}

private ApplicationHistoryDTO mapToDTO(ApplicationHistory history) {

    ApplicationHistoryDTO dto = new ApplicationHistoryDTO();

    dto.setId(history.getId());
    dto.setStatus(history.getStatus());
    dto.setChangedDate(history.getChangedDate());

    // entity -> dto
    dto.setApplicationId(history.getApplication().getId());

    return dto;
}

private ApplicationHistory mapToEntity(ApplicationHistoryDTO dto) {

    if (dto.getApplicationId() == null) {
        throw new RuntimeException("ApplicationId cannot be null");
    }

    JobApplication jobApplication = JobApplicationRepo
            .findById(dto.getApplicationId())
            .orElseThrow(() -> new ResourceNotFoundException("JobApplication not found"));

    ApplicationHistory history = new ApplicationHistory();
    history.setStatus(dto.getStatus());
    history.setChangedDate(dto.getChangedDate());
    history.setApplication(jobApplication);

    return history;
}
public ApplicationHistoryDTO createHistory(ApplicationHistoryDTO dto) {
	ApplicationHistory history=mapToEntity(dto);
	ApplicationHistory saved=ApplicationHistoryRepo.save(history);
	return mapToDTO(saved);
}


public List<ApplicationHistoryDTO> getAllHistory(){
	return ApplicationHistoryRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
}
public ApplicationHistoryDTO getHistoryById(UUID id) {
	ApplicationHistory history=ApplicationHistoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("history not found"));
return mapToDTO(history);
}



public void deleteHistory(UUID id) {
	ApplicationHistory history=ApplicationHistoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("history not found"));
ApplicationHistoryRepo.delete(history);

}
}
