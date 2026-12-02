package com.nexora.commerce.dto;

import java.util.UUID;

import com.nexora.commerce.enums.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserDto{
		UUID id;
		@NotBlank String firstName;
		@NotBlank String lastName;
		@NotBlank @Email String email;
		@NotBlank String phone;
		UserRole role;
		AddressDto address;
}
