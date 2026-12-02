package com.nexora.commerce.user.service;

import java.util.List;
import java.util.UUID;

import com.nexora.commerce.user.UserNotFoundException;
import com.nexora.commerce.user.dto.UserDto;

import jakarta.validation.Valid;

public interface UserService {

	UserDto createUser(@Valid UserDto user);

	List<UserDto> getAllUsers();

	UserDto getUsersById(UUID userId) throws UserNotFoundException;

	boolean deleteUserById(UUID userId) throws UserNotFoundException;

	UserDto updateUserById(UUID id, @Valid UserDto user) throws UserNotFoundException;
}
