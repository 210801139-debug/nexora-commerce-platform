package com.nexora.commerce.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.nexora.commerce.dto.UserDto;
import com.nexora.commerce.entity.UserT;
import com.nexora.commerce.exceptions.UserNotFoundException;
import com.nexora.commerce.mapper.UserMapper;
import com.nexora.commerce.repository.UserRepository;
import com.nexora.commerce.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final UserMapper userMapper;

	public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
		this.userRepository = userRepository;
		this.userMapper = userMapper;
	}

	@Override
	public UserDto createUser(UserDto user) {
		return userMapper.toDTO(userRepository.save(userMapper.toEntity(user)));
	}

	@Override
	public List<UserDto> getAllUsers() {
		return userRepository.findAll().stream().map(userMapper::toDTO).toList();
	}

	@Override
	public UserDto getUsersById(UUID userId) throws UserNotFoundException {
		UserT user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("No user found with this UserId"));
		return userMapper.toDTO(user);
	}

	@Override
	public boolean deleteUserById(UUID userId) throws UserNotFoundException {
		UserT user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("No user found with this UserId"));
		userRepository.delete(user);
		return true;
	}

	@Override
	public UserDto updateUserById(UUID userId, UserDto user) throws UserNotFoundException {
		UserT existingUser = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("No user found with this UserId"));
		userMapper.updateEntity(user, existingUser);
		return userMapper.toDTO(userRepository.save(existingUser));
	}
}
