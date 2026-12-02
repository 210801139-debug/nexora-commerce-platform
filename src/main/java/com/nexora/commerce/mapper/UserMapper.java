package com.nexora.commerce.mapper;

import org.springframework.stereotype.Component;

import com.nexora.commerce.dto.AddressDto;
import com.nexora.commerce.dto.UserDto;
import com.nexora.commerce.entity.AddressT;
import com.nexora.commerce.entity.UserT;

@Component
public class UserMapper {

	public UserDto toDTO(UserT user) {
		return new UserDto(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail(), user.getPhone(),
				user.getRole(), toAddressDTO(user.getAddress()));
	}

	public UserT toEntity(UserDto userDto) {
		UserT user = new UserT(userDto.getFirstName(), userDto.getLastName());
		updateEntity(userDto, user);
		return user;
	}

	public void updateEntity(UserDto userDto, UserT user) {
		user.setFirstName(userDto.getFirstName());
		user.setLastName(userDto.getLastName());
		user.setEmail(userDto.getEmail());
		user.setPhone(userDto.getPhone());
		if (userDto.getRole() != null) {
			user.setRole(userDto.getRole());
		}
		user.setAddress(toAddressEntity(userDto.getAddress()));
	}

	private AddressDto toAddressDTO(AddressT address) {
		if (address == null) {
			return null;
		}
		return new AddressDto(address.getHouseNo(), address.getStreet(), address.getCity(),
				address.getState(), address.getCountry(), address.getZipcode());
	}

	private AddressT toAddressEntity(AddressDto addressDto) {
		if (addressDto == null) {
			return null;
		}
		AddressT address = new AddressT();
		address.setHouseNo(addressDto.getHouseNo());
		address.setStreet(addressDto.getStreet());
		address.setCity(addressDto.getCity());
		address.setState(addressDto.getState());
		address.setCountry(addressDto.getCountry());
		address.setZipcode(addressDto.getZipcode());
		return address;
	}
}