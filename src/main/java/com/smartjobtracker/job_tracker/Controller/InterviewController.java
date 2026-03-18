package com.smartjobtracker.job_tracker.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;
import com.smartjobtracker.job_tracker.Service.InterviewService;
import com.smartjobtracker.job_tracker.dto.InterviewDTO;

@RestController
@RequestMapping("/interviews")
public class InterviewController {

    private final InterviewService service;

    public InterviewController(InterviewService service) {
        this.service = service;
    }

    @PostMapping
    public InterviewDTO create(@RequestBody InterviewDTO dto) {
        return service.createInterview(dto);
    }

    @GetMapping
    public List<InterviewDTO> getAll() {
        return service.getAllInterviews();
    }

    @GetMapping("/{id}")
    public InterviewDTO getById(@PathVariable UUID id) {
        return service.getInterviewById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.deleteInterview(id);
    }
}