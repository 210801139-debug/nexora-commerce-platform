package com.nexora.commerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductDto {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @NotBlank(message = "Product name cannot be null")
    private String name;
    @NotBlank(message = "Product description cannot be null")
    private String description;
    @NotNull(message = "Product price cannot be null")
    private BigDecimal price;
    @NotNull(message = "Product stock quantity cannot be null")
    private Integer stockQuantity;
    @NotBlank(message = "Product category cannot be null")
    private String category;
    @NotBlank(message = "Product image URL cannot be null")
    private String imageUrl;
    @NotNull(message = "Product active status cannot be null")
    private Boolean active = true;

    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

}
