package com.nexora.commerce.user.dto;

import java.util.UUID;

import com.nexora.commerce.user.enums.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserDto(
		UUID id,
		@NotBlank String firstName,
		@NotBlank String lastName,
		@NotBlank @Email String email,
		@NotBlank String phone,
		UserRole role,
		AddressDto address) {
}
