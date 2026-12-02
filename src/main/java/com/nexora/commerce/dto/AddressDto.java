package com.nexora.commerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressDto{
		int houseNo;
		String street;
		String city;
		String state;
		String country;
		int zipcode;
}
