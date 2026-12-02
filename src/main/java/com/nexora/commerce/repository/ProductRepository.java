package com.nexora.commerce.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexora.commerce.entity.ProductT;

public interface ProductRepository extends JpaRepository<ProductT, UUID>{
}
