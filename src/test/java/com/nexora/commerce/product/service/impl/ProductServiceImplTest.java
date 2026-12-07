package com.nexora.commerce.product.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.nexora.commerce.dto.ProductDto;
import com.nexora.commerce.entity.ProductT;
import com.nexora.commerce.exceptions.ProductNotFoundException;
import com.nexora.commerce.mapper.ProductMapper;
import com.nexora.commerce.repository.ProductRepository;
import com.nexora.commerce.service.impl.ProductServiceImpl;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    private ProductDto sampleDto() {
        ProductDto dto = new ProductDto();
        dto.setName("Wireless Mouse");
        dto.setDescription("2.4GHz ergonomic wireless mouse");
        dto.setPrice(new BigDecimal("799.00"));
        dto.setStockQuantity(25);
        dto.setCategory("Electronics");
        dto.setImageUrl("https://example.com/mouse.png");
        dto.setActive(true);
        return dto;
    }

    private ProductT sampleEntity() {
        ProductT entity = new ProductT();
        entity.setId(UUID.randomUUID());
        entity.setName("Wireless Mouse");
        entity.setDescription("2.4GHz ergonomic wireless mouse");
        entity.setPrice(new BigDecimal("799.00"));
        entity.setStockQuantity(25);
        entity.setCategory("Electronics");
        entity.setImageUrl("https://example.com/mouse.png");
        entity.setActive(true);
        return entity;
    }

    @Test
    void getAllProductsReturnsMappedDtos() {
        ProductT first = sampleEntity();
        ProductT second = sampleEntity();
        ProductDto firstDto = sampleDto();
        ProductDto secondDto = sampleDto();
        when(productRepository.findAll()).thenReturn(List.of(first, second));
        when(productMapper.toDto(first)).thenReturn(firstDto);
        when(productMapper.toDto(second)).thenReturn(secondDto);

        List<ProductDto> result = productService.getAllProducts();

        assertEquals(2, result.size());
        assertSame(firstDto, result.get(0));
        assertSame(secondDto, result.get(1));
    }

    @Test
    void getActiveProductsFiltersByActiveFlag() {
        ProductT activeProduct = sampleEntity();
        ProductDto activeDto = sampleDto();
        when(productRepository.findByActive(true)).thenReturn(List.of(activeProduct));
        when(productMapper.toDto(activeProduct)).thenReturn(activeDto);

        List<ProductDto> result = productService.getActiveProducts(true);

        assertEquals(1, result.size());
        assertSame(activeDto, result.get(0));
        verify(productRepository).findByActive(true);
    }

    @Test
    void getProductByIdReturnsProductWhenFound() {
        UUID id = UUID.randomUUID();
        ProductT entity = sampleEntity();
        ProductDto dto = sampleDto();
        when(productRepository.findById(id)).thenReturn(Optional.of(entity));
        when(productMapper.toDto(entity)).thenReturn(dto);

        assertSame(dto, productService.getProductById(id));
    }

    @Test
    void getProductByIdThrowsWhenNotFound() {
        UUID id = UUID.randomUUID();
        when(productRepository.findById(id)).thenReturn(Optional.empty());

        ProductNotFoundException exception = assertThrows(ProductNotFoundException.class,
                () -> productService.getProductById(id));

        assertEquals("Product not found with id: " + id, exception.getMessage());
    }

    @Test
    void createProductPersistsEntityAndReturnsDto() {
        ProductDto request = sampleDto();
        ProductT entity = sampleEntity();
        ProductDto savedDto = sampleDto();
        when(productMapper.toEntity(request)).thenReturn(entity);
        when(productMapper.toDto(entity)).thenReturn(savedDto);

        assertSame(savedDto, productService.createProduct(request));

        verify(productRepository).save(entity);
    }

    @Test
    void updateProductUpdatesEveryFieldAndSaves() {
        UUID id = UUID.randomUUID();
        ProductT existing = sampleEntity();
        ProductDto request = new ProductDto();
        request.setName("Updated Mouse");
        request.setDescription("Updated description");
        request.setPrice(new BigDecimal("699.00"));
        request.setStockQuantity(40);
        request.setCategory("Accessories");
        request.setImageUrl("https://example.com/mouse-2.png");
        request.setActive(false);
        ProductDto updatedDto = sampleDto();
        when(productRepository.findById(id)).thenReturn(Optional.of(existing));
        when(productMapper.toDto(existing)).thenReturn(updatedDto);

        assertSame(updatedDto, productService.updateProduct(id, request));

        assertEquals("Updated Mouse", existing.getName());
        assertEquals("Updated description", existing.getDescription());
        assertEquals(new BigDecimal("699.00"), existing.getPrice());
        assertEquals(40, existing.getStockQuantity());
        assertEquals("Accessories", existing.getCategory());
        assertEquals("https://example.com/mouse-2.png", existing.getImageUrl());
        assertEquals(false, existing.getActive());
        verify(productRepository).save(existing);
    }

    @Test
    void updateProductThrowsWhenNotFound() {
        UUID id = UUID.randomUUID();
        when(productRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                () -> productService.updateProduct(id, sampleDto()));

        verify(productRepository, never()).save(any(ProductT.class));
    }

    @Test
    void deleteProductRemovesExistingProduct() {
        UUID id = UUID.randomUUID();
        ProductT existing = sampleEntity();
        when(productRepository.findById(id)).thenReturn(Optional.of(existing));

        productService.deleteProduct(id);

        verify(productRepository).delete(existing);
    }

    @Test
    void deleteProductThrowsWhenNotFound() {
        UUID id = UUID.randomUUID();
        when(productRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> productService.deleteProduct(id));

        verify(productRepository, never()).delete(any(ProductT.class));
    }
}
