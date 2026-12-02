package com.nexora.commerce.user.mapper;

import org.springframework.stereotype.Component;

import com.nexora.commerce.user.dto.AddressDto;
import com.nexora.commerce.user.dto.UserDto;
import com.nexora.commerce.user.entity.Address;
import com.nexora.commerce.user.entity.User;

@Component
public class UserMapper {

	public UserDto toDTO(User user) {
		return new UserDto(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail(), user.getPhone(),
				user.getRole(), toDTO(user.getAddress()));
	}

	public User toEntity(UserDto userDto) {
		User user = new User(userDto.firstName(), userDto.lastName());
		updateEntity(userDto, user);
		return user;
	}

	public void updateEntity(UserDto userDto, User user) {
		user.setFirstName(userDto.firstName());
		user.setLastName(userDto.lastName());
		user.setEmail(userDto.email());
		user.setPhone(userDto.phone());
		if (userDto.role() != null) {
			user.setRole(userDto.role());
		}
		user.setAddress(toEntity(userDto.address()));
	}

	private AddressDto toDTO(Address address) {
		if (address == null) {
			return null;
		}
		return new AddressDto(address.getHouseNo(), address.getStreet(), address.getCity(),
				address.getState(), address.getCountry(), address.getZipcode());
	}

	private Address toEntity(AddressDto addressDto) {
		if (addressDto == null) {
			return null;
		}
		Address address = new Address();
		address.setHouseNo(addressDto.houseNo());
		address.setStreet(addressDto.street());
		address.setCity(addressDto.city());
		address.setState(addressDto.state());
		address.setCountry(addressDto.country());
		address.setZipcode(addressDto.zipcode());
		return address;
	}
}