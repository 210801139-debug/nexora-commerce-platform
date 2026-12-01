package com.app.ecom.mapper;

import com.app.ecom.entity.UserT;
import com.app.ecom.dto.User;

public class UserMapper {

    // Entity to DTO
    public  User toDTO(UserT userT) {

        User user = new User();

        user.setId(userT.getId());
        user.setFirstName(userT.getFirstName());
        user.setLastName(userT.getLastName());

        return user;
    }

    // DTO to Entity
    public UserT toEntity(User user) {

        UserT userT = new UserT();

        userT.setId(user.getId());
        userT.setFirstName(user.getFirstName());
        userT.setLastName(user.getLastName());

        return userT;
    }
}