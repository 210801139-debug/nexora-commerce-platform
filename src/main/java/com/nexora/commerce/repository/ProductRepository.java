package com.nexora.commerce.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nexora.commerce.entity.ProductT;

@Repository
public interface ProductRepository extends JpaRepository<ProductT, UUID> {
    List<ProductT> findByActive(boolean active);
}
