package com.nexora.commerce.user.dto;

public record AddressDto(
		int houseNo,
		String street,
		String city,
		String state,
		String country,
		int zipcode) {
}
