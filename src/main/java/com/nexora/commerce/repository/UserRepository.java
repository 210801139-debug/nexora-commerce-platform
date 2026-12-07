package com.nexora.commerce.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nexora.commerce.entity.UserT;

@Repository
public interface UserRepository extends JpaRepository<UserT, UUID> {

}
