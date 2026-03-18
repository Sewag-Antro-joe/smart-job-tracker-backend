package com.smartjobtracker.job_tracker.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smartjobtracker.job_tracker.Entity.User;
import com.smartjobtracker.job_tracker.Repository.UserRepository;
import com.smartjobtracker.job_tracker.dto.UserDTO;
import com.smartjobtracker.job_tracker.exception.ResourceNotFoundException;

@Service
public class UserService {
private final UserRepository userRepository;

public UserService(UserRepository userRepository) {
	this.userRepository=userRepository;
}

private UserDTO mapToDTO(User user) {
	UserDTO dto=new UserDTO();
	dto.setId(user.getId());
	dto.setName(user.getName());
	dto.setEmail(user.getEmail());
	return dto;
	
}

private User mapToEntity(UserDTO dto) {
	User user=new User();
	
	user.setName(dto.getName());
	user.setEmail(dto.getEmail());
	user.setCreatedDate(LocalDate.now());
	return user;
	
}
public void updateUser(String id, User updatedUser) {

    User user = userRepository.findById(UUID.fromString(id))
            .orElseThrow(() -> new RuntimeException("User not found"));

    user.setName(updatedUser.getName());
    user.setEmail(updatedUser.getEmail());

    userRepository.save(user);
}

public UserDTO createUser(UserDTO userDTO) {
	User user=mapToEntity(userDTO);
	User savedUser=userRepository.save(user);
	return mapToDTO(savedUser);
}

public List<UserDTO> getAllUsers(){
	return userRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
}
public  UserDTO getUserById(UUID id) {
	User user=userRepository.findById(id)
			.orElseThrow(()->new ResourceNotFoundException("User not found with id"+id));
	return mapToDTO(user);
}
public void deleteUser(UUID id) {
	User user=userRepository.findById(id)
			
			.orElseThrow(()->new ResourceNotFoundException("User not found with id"+id));
	userRepository.delete(user);
}
}
