package com.nexora.commerce.user.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nexora.commerce.user.UserNotFoundException;
import com.nexora.commerce.user.dto.UserDto;
import com.nexora.commerce.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userServiceArg) {
		this.userService = userServiceArg;
	}

	@PostMapping
	public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto user) {
		return ResponseEntity.status(201).body(userService.createUser(user));
	}

	@GetMapping
	public ResponseEntity<List<UserDto>> getAllUsers() {
		return ResponseEntity.ok(userService.getAllUsers());
	}

	@GetMapping("/{userId}")
	public ResponseEntity<UserDto> getUserById(@PathVariable UUID userId) throws UserNotFoundException {
		return ResponseEntity.ok(userService.getUsersById(userId));
	}

	@DeleteMapping("/{userId}")
	public ResponseEntity<Void> deleteUserById(@PathVariable UUID userId) throws UserNotFoundException {
		if (userService.deleteUserById(userId)) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

	@PutMapping("/{userId}")
	public ResponseEntity<UserDto> updateUser(@PathVariable UUID userId, @Valid @RequestBody UserDto user)
			throws UserNotFoundException {
		return ResponseEntity.ok(userService.updateUserById(userId, user));
	}
}
