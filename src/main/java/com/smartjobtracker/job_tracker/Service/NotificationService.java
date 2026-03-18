package com.smartjobtracker.job_tracker.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smartjobtracker.job_tracker.Entity.Notification;
import com.smartjobtracker.job_tracker.Entity.User;
import com.smartjobtracker.job_tracker.Repository.NotificationRepository;
import com.smartjobtracker.job_tracker.Repository.UserRepository;
import com.smartjobtracker.job_tracker.dto.NotificationDTO;
import com.smartjobtracker.job_tracker.exception.ResourceNotFoundException;

@Service
public class NotificationService {

	private final NotificationRepository notificationRepo;
	private final UserRepository userRepo;
	
	public NotificationService( NotificationRepository notificationRepo,UserRepository userrepo) {
		this.notificationRepo=notificationRepo;
		this.userRepo=userrepo;
	}
	
	
	private NotificationDTO mapToDTO(Notification notification) {
		NotificationDTO dto=new NotificationDTO();
		dto.setId(notification.getId());
		dto.setMessage(notification.getMessage());
		dto.setType(notification.getType());
		dto.setReminderDate(notification.getReminderDate());
		dto.setUserId(notification.getUser().getId());
		return dto;
	}
	private Notification mapToEntity(NotificationDTO dto) {
		Notification notification=new Notification();
	
		notification.setMessage(dto.getMessage());
		notification.setReminderDate(dto.getReminderDate());
		notification.setType(dto.getType());
		
		User user=userRepo.findById(dto.getUserId()).orElseThrow(()->new ResourceNotFoundException("user not found"));
		notification.setUser(user);
		return notification;
	}
	public NotificationDTO createdNotification(NotificationDTO  dto) {
		Notification notification=mapToEntity(dto);
		Notification saved=notificationRepo.save(notification);
		return mapToDTO(saved);
	}
	public List<NotificationDTO> getAllNotifications(){
		return notificationRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
		
	}
	public NotificationDTO getNotificationById(UUID id) {
		Notification notification=notificationRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("notification not found"));
	return mapToDTO(notification);
	}
	public void deleteNotification(UUID id) {
		Notification notification=notificationRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Notification not found"));
	notificationRepo.delete(notification);
	}
	
	

}
