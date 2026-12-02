package com.nexora.commerce.user.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.nexora.commerce.user.UserNotFoundException;
import com.nexora.commerce.user.dto.UserDto;
import com.nexora.commerce.user.entity.User;
import com.nexora.commerce.user.mapper.UserMapper;
import com.nexora.commerce.user.repository.UserRepository;
import com.nexora.commerce.user.service.UserService;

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
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("No user found with this UserId"));
		return userMapper.toDTO(user);
	}

	@Override
	public boolean deleteUserById(UUID userId) throws UserNotFoundException {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("No user found with this UserId"));
		userRepository.delete(user);
		return true;
	}

	@Override
	public UserDto updateUserById(UUID userId, UserDto user) throws UserNotFoundException {
		User existingUser = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("No user found with this UserId"));
		userMapper.updateEntity(user, existingUser);
		return userMapper.toDTO(userRepository.save(existingUser));
	}
}
