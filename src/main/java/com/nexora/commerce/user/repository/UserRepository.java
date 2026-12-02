package com.nexora.commerce.user.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexora.commerce.user.entity.User;

public interface UserRepository extends JpaRepository<User, UUID> {

}
