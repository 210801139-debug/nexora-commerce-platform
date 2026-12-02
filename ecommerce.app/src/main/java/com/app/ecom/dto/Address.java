package com.app.ecom.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {

	private int houseNo;
	private String street;
	private String city;
	private String state;
	private String country;
	private int zipcode;
}
