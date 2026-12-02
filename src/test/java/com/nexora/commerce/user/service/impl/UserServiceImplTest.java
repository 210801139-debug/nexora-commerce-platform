package com.nexora.commerce.user.service.impl;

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

import com.nexora.commerce.dto.UserDto;
import com.nexora.commerce.entity.UserT;
import com.nexora.commerce.mapper.UserMapper;
import com.nexora.commerce.repository.UserRepository;
import com.nexora.commerce.service.impl.UserServiceImpl;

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
		UserT existingUser = new UserT("Ada", "Lovelace");
		when(userRepository.findById(userId)).thenReturn(Optional.of(existingUser));

		assertTrue(userService.deleteUserById(userId));

		verify(userRepository).delete(existingUser);
	}

	@Test
	void updateUserByIdMapsSavedUserToResponse() throws Exception {
		UUID userId = UUID.randomUUID();
		UserDto request = new UserDto(null, "Ada", "Lovelace", "ada@example.com", "123", null, null);
		UserT existingUser = new UserT("Ada", "Lovelace");
		UserT savedUser = new UserT("Ada", "Lovelace");
		UserDto expected = new UserDto(null, "Ada", "Lovelace", "ada@example.com", "123", null, null);
		when(userRepository.findById(userId)).thenReturn(Optional.of(existingUser));
		when(userRepository.save(existingUser)).thenReturn(savedUser);
		when(userMapper.toDTO(savedUser)).thenReturn(expected);

		assertEquals(expected, userService.updateUserById(userId, request));

		verify(userMapper).updateEntity(request, existingUser);
		verify(userRepository).save(existingUser);
	}
}
