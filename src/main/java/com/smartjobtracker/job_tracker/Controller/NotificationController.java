package com.smartjobtracker.job_tracker.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartjobtracker.job_tracker.Service.NotificationService;
import com.smartjobtracker.job_tracker.dto.NotificationDTO;


@RestController
@RequestMapping("/notifications")
public class NotificationController {
private final NotificationService notificationService;
public NotificationController(NotificationService notificationService) {
	this.notificationService=notificationService;
}
@PostMapping
public NotificationDTO createNotification(@RequestBody NotificationDTO dto) {
	return notificationService.createdNotification(dto);
}
@GetMapping
public List<NotificationDTO>getAllNotification(){
	return notificationService.getAllNotifications();
}@GetMapping("/{id}")
public NotificationDTO getNotification(@PathVariable UUID id) {
	return notificationService.getNotificationById(id);
}
@DeleteMapping("/{id}")
public void deleteNotification(@PathVariable UUID id) {
	notificationService.deleteNotification(id);
}

}
