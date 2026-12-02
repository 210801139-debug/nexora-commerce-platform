package com.app.ecom.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.ecom.entity.UserT;

public interface UserRepository extends JpaRepository<UserT, UUID> {

}
