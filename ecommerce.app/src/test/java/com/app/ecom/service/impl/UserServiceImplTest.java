package com.app.ecom.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.app.ecom.dto.User;
import com.app.ecom.entity.UserT;
import com.app.ecom.mapper.UserMapper;
import com.app.ecom.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

	@Mock
	private UserRepository userRepository;

	@Mock
	private UserMapper userMapper;

	@InjectMocks
	private UserServiceImpl userService;

	@Test
	void deleteUserByIdDeletesExistingUserAndReturnsTrue() throws Exception {
		UUID userId = UUID.randomUUID();
		UserT existingUser = new UserT();
		when(userRepository.findById(userId)).thenReturn(Optional.of(existingUser));

		assertTrue(userService.deleteUserById(userId));

		verify(userRepository).delete(existingUser);
	}

	@Test
	void updateUserByIdMapsSavedUserToResponse() throws Exception {
		UUID userId = UUID.randomUUID();
		User request = new User();
		UserT existingUser = new UserT();
		UserT savedUser = new UserT();
		User expected = new User();
		when(userRepository.findById(userId)).thenReturn(Optional.of(existingUser));
		when(userRepository.save(existingUser)).thenReturn(savedUser);
		when(userMapper.toDTO(savedUser)).thenReturn(expected);

		assertEquals(expected, userService.updateUserById(userId, request));

		verify(userMapper).updateEntity(request, existingUser);
		verify(userRepository).save(existingUser);
	}
}
