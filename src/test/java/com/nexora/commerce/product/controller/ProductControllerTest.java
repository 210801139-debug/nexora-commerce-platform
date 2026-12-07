package com.nexora.commerce.product.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.nexora.commerce.controller.ProductController;
import com.nexora.commerce.dto.ProductDto;
import com.nexora.commerce.exceptions.ProductNotFoundException;
import com.nexora.commerce.service.ProductService;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    private ProductDto sampleDto(UUID id) {
        ProductDto dto = new ProductDto();
        dto.setId(id);
        dto.setName("Wireless Mouse");
        dto.setDescription("2.4GHz ergonomic wireless mouse");
        dto.setPrice(new BigDecimal("799.00"));
        dto.setStockQuantity(25);
        dto.setCategory("Electronics");
        dto.setImageUrl("https://example.com/mouse.png");
        dto.setActive(true);
        return dto;
    }

    @Test
    void getProductsReturnsOkWithList() {
        UUID id = UUID.randomUUID();
        ProductDto dto = sampleDto(id);
        when(productService.getAllProducts()).thenReturn(List.of(dto));

        ResponseEntity<List<ProductDto>> response = productController.getProducts();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody().get(0));
        verify(productService).getAllProducts();
    }

    @Test
    void getActiveProductsReturnsOkWithList() {
        UUID id = UUID.randomUUID();
        ProductDto dto = sampleDto(id);
        when(productService.getActiveProducts(true)).thenReturn(List.of(dto));

        ResponseEntity<List<ProductDto>> response = productController.getActiveProducts(true);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody().get(0));
        verify(productService).getActiveProducts(true);
    }

    @Test
    void getProductByIdReturnsOk() {
        UUID id = UUID.randomUUID();
        ProductDto dto = sampleDto(id);
        when(productService.getProductById(id)).thenReturn(dto);

        ResponseEntity<ProductDto> response = productController.getProductById(id);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(dto, response.getBody());
        verify(productService).getProductById(id);
    }

    @Test
    void getProductByIdPropagatesNotFound() {
        UUID id = UUID.randomUUID();
        when(productService.getProductById(id))
                .thenThrow(new ProductNotFoundException("Product not found with id: " + id));

        assertThrows(ProductNotFoundException.class, () -> productController.getProductById(id));
    }

    @Test
    void createProductReturnsCreated() {
        UUID id = UUID.randomUUID();
        ProductDto request = sampleDto(null);
        ProductDto created = sampleDto(id);
        when(productService.createProduct(request)).thenReturn(created);

        ResponseEntity<ProductDto> response = productController.createProduct(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(created, response.getBody());
        verify(productService).createProduct(request);
    }

    @Test
    void updateProductReturnsOk() {
        UUID id = UUID.randomUUID();
        ProductDto request = sampleDto(null);
        ProductDto updated = sampleDto(id);
        when(productService.updateProduct(id, request)).thenReturn(updated);

        ResponseEntity<ProductDto> response = productController.updateProduct(id, request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(updated, response.getBody());
        verify(productService).updateProduct(id, request);
    }

    @Test
    void updateProductPropagatesNotFound() {
        UUID id = UUID.randomUUID();
        when(productService.updateProduct(eq(id), any(ProductDto.class)))
                .thenThrow(new ProductNotFoundException("Product not found with id: " + id));

        assertThrows(ProductNotFoundException.class,
                () -> productController.updateProduct(id, sampleDto(null)));
    }

    @Test
    void deleteProductReturnsNoContent() {
        UUID id = UUID.randomUUID();

        ResponseEntity<Void> response = productController.deleteProduct(id);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
        verify(productService).deleteProduct(id);
    }

    @Test
    void deleteProductPropagatesNotFound() {
        UUID id = UUID.randomUUID();
        doThrow(new ProductNotFoundException("Product not found with id: " + id))
                .when(productService).deleteProduct(id);

        assertThrows(ProductNotFoundException.class, () -> productController.deleteProduct(id));
    }
}
