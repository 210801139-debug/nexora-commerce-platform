package com.nexora.commerce.service;

import java.util.List;
import java.util.UUID;

import com.nexora.commerce.dto.ProductDto;

public interface ProductService {

    List<ProductDto> getAllProducts();

    ProductDto getProductById(UUID id);

    ProductDto createProduct(ProductDto productDto);

    ProductDto updateProduct(UUID id, ProductDto productDto);

    void deleteProduct(UUID id);

    List<ProductDto> getActiveProducts(boolean active);

}
