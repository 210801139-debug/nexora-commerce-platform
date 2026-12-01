package com.app.ecom.service;

import java.util.List;
import java.util.UUID;

import com.app.ecom.UserNotFoundException;
import com.app.ecom.dto.User;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public interface UserService {

	User createUser(@Valid User user);

	List<User> getAllUsers();

	User getUsersById(@Valid @NotBlank UUID userId) throws UserNotFoundException;

	boolean deleteUserById(@Valid @NotBlank UUID userId) throws UserNotFoundException;
	
	User updateUserById( UUID id,@Valid User user) throws UserNotFoundException;
}
