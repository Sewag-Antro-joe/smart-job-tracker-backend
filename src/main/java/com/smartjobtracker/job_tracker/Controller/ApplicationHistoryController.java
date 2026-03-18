package com.smartjobtracker.job_tracker.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.*;

import com.smartjobtracker.job_tracker.Service.ApplicationHistoryService;
import com.smartjobtracker.job_tracker.dto.ApplicationHistoryDTO;

@RestController
@RequestMapping("/history")
public class ApplicationHistoryController {

    private final ApplicationHistoryService historyService;

    public ApplicationHistoryController(ApplicationHistoryService historyService) {
        this.historyService = historyService;
    }

    @PostMapping
    public ApplicationHistoryDTO createHistory(@RequestBody ApplicationHistoryDTO dto) {
        return historyService.createHistory(dto);
    }

    @GetMapping
    public List<ApplicationHistoryDTO> getAllHistory() { 
        return historyService.getAllHistory();
    }
   
    @GetMapping("/{id}")
    public ApplicationHistoryDTO getHistory(@PathVariable UUID id) {
        return historyService.getHistoryById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteHistory(@PathVariable UUID id) {
        historyService.deleteHistory(id);
    }
}