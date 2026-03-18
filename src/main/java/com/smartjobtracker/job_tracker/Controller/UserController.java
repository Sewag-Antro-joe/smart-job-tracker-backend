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

import com.smartjobtracker.job_tracker.Entity.User;
import com.smartjobtracker.job_tracker.Service.UserService;
import com.smartjobtracker.job_tracker.dto.UserDTO;

@RestController
@RequestMapping("/users")
public class UserController {
     public UserController(UserService userService){
    	 this.userService=userService;
    	 
     }
	private final UserService userService;
	
	
	@GetMapping
	public List<UserDTO> getAllUsers(){
		return userService.getAllUsers();
	}
	@PostMapping
	public UserDTO  createUser(@RequestBody UserDTO userDto) {
		return userService.createUser(userDto);
	}
	@GetMapping("/{id}")
	public UserDTO getUser(@PathVariable UUID id) {
		return userService.getUserById(id);
	}  @PutMapping("/{id}")
    public String updateUser(@PathVariable String id, @RequestBody User user) {
        userService.updateUser(id, user);
        return "User updated successfully";
    }
	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable UUID id) {
userService.deleteUser(id);
return "User Deleted Successfully";
	}
	
	
}
