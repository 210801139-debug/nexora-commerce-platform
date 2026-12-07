package com.nexora.commerce.mapper;

import org.springframework.stereotype.Component;

import com.nexora.commerce.dto.ProductDto;
import com.nexora.commerce.entity.ProductT;

@Component
public class ProductMapper {

    public ProductDto toDto(ProductT product) {
        return new ProductDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getCategory(),
                product.getImageUrl(),
                product.getActive(),
                product.getCreatedAt(),
                product.getUpdatedAt());
    }

    public ProductT toEntity(ProductDto productDto) {
        ProductT product = new ProductT();
        product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setStockQuantity(productDto.getStockQuantity());
        product.setCategory(productDto.getCategory());
        product.setImageUrl(productDto.getImageUrl());
        product.setActive(productDto.getActive());
        product.setCreatedAt(productDto.getCreatedAt());
        product.setUpdatedAt(productDto.getUpdatedAt());
        return product;
    }
}