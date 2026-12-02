package com.app.ecom.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.app.ecom.UserNotFoundException;
import com.app.ecom.dto.User;
import com.app.ecom.entity.UserT;
import com.app.ecom.mapper.UserMapper;
import com.app.ecom.repository.UserRepository;
import com.app.ecom.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final UserMapper userMapper;

	public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
		this.userRepository = userRepository;
		this.userMapper = userMapper;
	}

	@Override
	public User createUser(User user) {
		return userMapper.toDTO(userRepository.save(userMapper.toEntity(user)));
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll().stream().map(userMapper::toDTO).toList();
	}

	@Override
	public User getUsersById(UUID userId) throws UserNotFoundException {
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
	public User updateUserById(UUID userId, User user) throws UserNotFoundException {
		UserT existingUser = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("No user found with this UserId"));
		userMapper.updateEntity(user, existingUser);
		return userMapper.toDTO(userRepository.save(existingUser));
	}
}
