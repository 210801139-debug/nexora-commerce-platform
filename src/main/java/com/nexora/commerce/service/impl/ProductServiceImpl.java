package com.nexora.commerce.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.nexora.commerce.dto.ProductDto;
import com.nexora.commerce.entity.ProductT;
import com.nexora.commerce.exceptions.ProductNotFoundException;
import com.nexora.commerce.mapper.ProductMapper;
import com.nexora.commerce.repository.ProductRepository;
import com.nexora.commerce.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public List<ProductDto> getAllProducts() {
        List<ProductDto> products = productRepository.findAll().stream()
                .map(productMapper::toDto)
                .toList();
        return products;
    }

    @Override
    public List<ProductDto> getActiveProducts(boolean active) {
        List<ProductDto> products = productRepository.findByActive(active).stream()
                .map(productMapper::toDto)
                .toList();
        return products;
    }

    @Override
    public ProductDto getProductById(UUID id) {

        ProductDto productDto = productRepository.findById(id)
                .map(productMapper::toDto)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));

        return productDto;

    }

    @Override
    public ProductDto createProduct(ProductDto productDto) {
        ProductT product = productMapper.toEntity(productDto);
        productRepository.save(product);
        return productMapper.toDto(product);
    }

    @Override
    public ProductDto updateProduct(UUID id, ProductDto productDto) {
        ProductT product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setStockQuantity(productDto.getStockQuantity());
        product.setCategory(productDto.getCategory());
        product.setImageUrl(productDto.getImageUrl());
        product.setActive(productDto.getActive());
        productRepository.save(product);
        return productMapper.toDto(product);
    }

    @Override
    public void deleteProduct(UUID id) {
        ProductT product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
        productRepository.delete(product);
    }

}
