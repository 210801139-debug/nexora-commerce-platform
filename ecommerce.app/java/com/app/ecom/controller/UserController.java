package com.app.ecom.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.ecom.UserNotFoundException;
import com.app.ecom.dto.User;
import com.app.ecom.service.UserService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private UserService userService;

	@Autowired
	public UserController(UserService userServiceArg) {
		super();
		this.userService = userServiceArg;
	}

	@PostMapping("/")
	public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
		return ResponseEntity.ok(userService.createUser(user));
	}

	@GetMapping("/")
	public ResponseEntity<List<User>> getAllUsers() {
		return ResponseEntity.ok(userService.getAllUsers());
	}

	@GetMapping("/{UserId}")
	public ResponseEntity<User> getUserById(@Valid @NotBlank @PathVariable UUID UserId) throws UserNotFoundException {
		return ResponseEntity.ok(userService.getUsersById(UserId));
	}
	
	@DeleteMapping("/{UserId}")
	public ResponseEntity<Void> DeleteUserById(@Valid @NotBlank @PathVariable  UUID UserId) throws UserNotFoundException {
		
		if(userService.deleteUserById(UserId))
			return ResponseEntity.noContent().build();
		else
			return ResponseEntity.notFound().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<User> updateUser(
	        @PathVariable UUID id,
	        @Valid @RequestBody User user) {
		
		User updatedUser=userService.updateUserById(id,user);

	    return ResponseEntity.ok(updatedUser);
	}

}
