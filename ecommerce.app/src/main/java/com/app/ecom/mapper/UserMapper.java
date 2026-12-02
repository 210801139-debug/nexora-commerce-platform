package com.app.ecom.mapper;

import org.springframework.stereotype.Component;

import com.app.ecom.dto.Address;
import com.app.ecom.dto.User;
import com.app.ecom.entity.AddressT;
import com.app.ecom.entity.UserT;

@Component
public class UserMapper {

	public User toDTO(UserT userT) {
		User user = new User();
		user.setId(userT.getId());
		user.setFirstName(userT.getFirstName());
		user.setLastName(userT.getLastName());
		user.setEmail(userT.getEmail());
		user.setPhone(userT.getPhone());
		user.setAddress(toDTO(userT.getAddress()));
		return user;
	}

	public UserT toEntity(User user) {
		UserT userT = new UserT();
		updateEntity(user, userT);
		return userT;
	}

	public void updateEntity(User user, UserT userT) {
		userT.setFirstName(user.getFirstName());
		userT.setLastName(user.getLastName());
		userT.setEmail(user.getEmail());
		userT.setPhone(user.getPhone());
		userT.setAddress(toEntity(user.getAddress()));
	}

	private Address toDTO(AddressT addressT) {
		if (addressT == null) {
			return null;
		}
		return new Address(addressT.getHouseNo(), addressT.getStreet(), addressT.getCity(),
				addressT.getState(), addressT.getCountry(), addressT.getZipcode());
	}

	private AddressT toEntity(Address address) {
		if (address == null) {
			return null;
		}
		AddressT addressT = new AddressT();
		addressT.setHouseNo(address.getHouseNo());
		addressT.setStreet(address.getStreet());
		addressT.setCity(address.getCity());
		addressT.setState(address.getState());
		addressT.setCountry(address.getCountry());
		addressT.setZipcode(address.getZipcode());
		return addressT;
	}
}