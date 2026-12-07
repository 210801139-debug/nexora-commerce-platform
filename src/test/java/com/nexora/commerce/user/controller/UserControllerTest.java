package com.nexora.commerce.user.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.nexora.commerce.controller.UserController;
import com.nexora.commerce.dto.UserDto;
import com.nexora.commerce.enums.UserRole;
import com.nexora.commerce.exceptions.UserNotFoundException;
import com.nexora.commerce.service.UserService;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    private UserDto sampleDto(UUID id) {
        return new UserDto(id, "Ada", "Lovelace", "ada@example.com", "9876543210",
                UserRole.CUSTOMER, null);
    }

    @Test
    void createUserReturnsCreated() {
        UUID id = UUID.randomUUID();
        UserDto request = sampleDto(null);
        UserDto created = sampleDto(id);
        when(userService.createUser(request)).thenReturn(created);

        ResponseEntity<UserDto> response = userController.createUser(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(created, response.getBody());
        verify(userService).createUser(request);
    }

    @Test
    void getAllUsersReturnsOkWithList() {
        UUID id = UUID.randomUUID();
        UserDto dto = sampleDto(id);
        when(userService.getAllUsers()).thenReturn(List.of(dto));

        ResponseEntity<List<UserDto>> response = userController.getAllUsers();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody().get(0));
        verify(userService).getAllUsers();
    }

    @Test
    void getUserByIdReturnsOk() throws Exception {
        UUID userId = UUID.randomUUID();
        UserDto dto = sampleDto(userId);
        when(userService.getUsersById(userId)).thenReturn(dto);

        ResponseEntity<UserDto> response = userController.getUserById(userId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody());
        verify(userService).getUsersById(userId);
    }

    @Test
    void getUserByIdPropagatesNotFound() throws Exception {
        UUID userId = UUID.randomUUID();
        when(userService.getUsersById(userId))
                .thenThrow(new UserNotFoundException("No user found with this UserId"));

        assertThrows(UserNotFoundException.class, () -> userController.getUserById(userId));
    }

    @Test
    void deleteUserByIdReturnsNoContentWhenDeleted() throws Exception {
        UUID userId = UUID.randomUUID();
        when(userService.deleteUserById(userId)).thenReturn(true);

        ResponseEntity<Void> response = userController.deleteUserById(userId);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
        verify(userService).deleteUserById(userId);
    }

    @Test
    void deleteUserByIdReturnsNotFoundWhenServiceReturnsFalse() throws Exception {
        UUID userId = UUID.randomUUID();
        when(userService.deleteUserById(userId)).thenReturn(false);

        ResponseEntity<Void> response = userController.deleteUserById(userId);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(userService).deleteUserById(userId);
    }

    @Test
    void deleteUserByIdPropagatesNotFound() throws Exception {
        UUID userId = UUID.randomUUID();
        when(userService.deleteUserById(userId))
                .thenThrow(new UserNotFoundException("No user found with this UserId"));

        assertThrows(UserNotFoundException.class, () -> userController.deleteUserById(userId));
    }

    @Test
    void updateUserReturnsOk() throws Exception {
        UUID userId = UUID.randomUUID();
        UserDto request = sampleDto(null);
        UserDto updated = sampleDto(userId);
        when(userService.updateUserById(eq(userId), any(UserDto.class))).thenReturn(updated);

        ResponseEntity<UserDto> response = userController.updateUser(userId, request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(updated, response.getBody());
        verify(userService).updateUserById(userId, request);
    }

    @Test
    void updateUserPropagatesNotFound() throws Exception {
        UUID userId = UUID.randomUUID();
        when(userService.updateUserById(eq(userId), any(UserDto.class)))
                .thenThrow(new UserNotFoundException("No user found with this UserId"));

        assertThrows(UserNotFoundException.class,
                () -> userController.updateUser(userId, sampleDto(null)));
    }
}
