package com.app.ecom.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;

import com.app.ecom.UserNotFoundException;
import com.app.ecom.dto.User;
import com.app.ecom.entity.UserT;
import com.app.ecom.mapper.UserMapper;
import com.app.ecom.repository.UserRepository;
import com.app.ecom.service.UserService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.NoArgsConstructor;


@NoArgsConstructor
public class UserServiceImpl implements UserService{
	
	private UserRepository userRepository;
	
	private UserMapper userMapper;
	
	
	@Autowired
	public UserServiceImpl(UserRepository userRepositoryArg,UserMapper userMapperArg) {
		this.userRepository = userRepositoryArg;
		this.userMapper=userMapperArg;
	}

	@Override
	public User createUser(@Valid User user) {
		
		UserT userEntity=userMapper.toEntity(user);
		
		UserT createdUser=userRepository.save(userEntity);
		
		return userMapper.toDTO(createdUser);
	}

	@Override
	public List<User> getAllUsers() {
		
		 List<User> users = userRepository.findAll()
	                .stream()
	                .map(userMapper::toDTO)
	                .toList();
		
		return users;
	}

	@Override
	public User getUsersById(@Valid @NotBlank UUID userId) throws UserNotFoundException {
		
		UserT user=userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException("No user found with this UserId"));
		
		return userMapper.toDTO(user);
	}

	@Override
	public boolean deleteUserById(@Valid @NotBlank UUID userId) throws UserNotFoundException {
		
		UserT user=userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException("No user found with this UserId"));
		
		userRepository.delete(user);
		
		return false;
	}
	
}
