package com.nexora.commerce.user.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nexora.commerce.dto.UserDto;
import com.nexora.commerce.entity.UserT;
import com.nexora.commerce.enums.UserRole;
import com.nexora.commerce.exceptions.UserNotFoundException;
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

    private UserDto sampleDto() {
        return new UserDto(null, "Ada", "Lovelace", "ada@example.com", "9876543210",
                UserRole.CUSTOMER, null);
    }

    private UserT sampleEntity() {
        UserT user = new UserT("Ada", "Lovelace");
        user.setEmail("ada@example.com");
        user.setPhone("9876543210");
        user.setRole(UserRole.CUSTOMER);
        return user;
    }

    @Test
    void createUserMapsPersistsAndReturnsDto() {
        UserDto request = sampleDto();
        UserT entity = sampleEntity();
        UserT saved = sampleEntity();
        UserDto expected = sampleDto();
        when(userMapper.toEntity(request)).thenReturn(entity);
        when(userRepository.save(entity)).thenReturn(saved);
        when(userMapper.toDTO(saved)).thenReturn(expected);

        assertSame(expected, userService.createUser(request));

        verify(userMapper).toEntity(request);
        verify(userRepository).save(entity);
        verify(userMapper).toDTO(saved);
    }

    @Test
    void getAllUsersReturnsMappedDtos() {
        UserT first = sampleEntity();
        UserT second = sampleEntity();
        UserDto firstDto = sampleDto();
        UserDto secondDto = sampleDto();
        when(userRepository.findAll()).thenReturn(List.of(first, second));
        when(userMapper.toDTO(first)).thenReturn(firstDto);
        when(userMapper.toDTO(second)).thenReturn(secondDto);

        List<UserDto> result = userService.getAllUsers();

        assertEquals(2, result.size());
        assertSame(firstDto, result.get(0));
        assertSame(secondDto, result.get(1));
    }

    @Test
    void getUsersByIdReturnsUserWhenFound() throws Exception {
        UUID userId = UUID.randomUUID();
        UserT entity = sampleEntity();
        UserDto expected = sampleDto();
        when(userRepository.findById(userId)).thenReturn(Optional.of(entity));
        when(userMapper.toDTO(entity)).thenReturn(expected);

        assertSame(expected, userService.getUsersById(userId));
    }

    @Test
    void getUsersByIdThrowsWhenNotFound() {
        UUID userId = UUID.randomUUID();
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        UserNotFoundException exception = assertThrows(UserNotFoundException.class,
                () -> userService.getUsersById(userId));

        assertEquals("No user found with this UserId", exception.getMessage());
    }

    @Test
    void deleteUserByIdDeletesExistingUserAndReturnsTrue() throws Exception {
        UUID userId = UUID.randomUUID();
        UserT existingUser = sampleEntity();
        when(userRepository.findById(userId)).thenReturn(Optional.of(existingUser));

        assertTrue(userService.deleteUserById(userId));

        verify(userRepository).delete(existingUser);
    }

    @Test
    void deleteUserByIdThrowsWhenNotFound() {
        UUID userId = UUID.randomUUID();
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.deleteUserById(userId));

        verify(userRepository, never()).delete(any(UserT.class));
    }

    @Test
    void updateUserByIdMapsSavedUserToResponse() throws Exception {
        UUID userId = UUID.randomUUID();
        UserDto request = sampleDto();
        UserT existingUser = sampleEntity();
        UserT savedUser = sampleEntity();
        UserDto expected = sampleDto();
        when(userRepository.findById(userId)).thenReturn(Optional.of(existingUser));
        when(userRepository.save(existingUser)).thenReturn(savedUser);
        when(userMapper.toDTO(savedUser)).thenReturn(expected);

        assertSame(expected, userService.updateUserById(userId, request));

        verify(userMapper).updateEntity(request, existingUser);
        verify(userRepository).save(existingUser);
    }

    @Test
    void updateUserByIdThrowsWhenNotFound() {
        UUID userId = UUID.randomUUID();
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class,
                () -> userService.updateUserById(userId, sampleDto()));

        verify(userMapper, never()).updateEntity(any(UserDto.class), any(UserT.class));
        verify(userRepository, never()).save(any(UserT.class));
    }
}
