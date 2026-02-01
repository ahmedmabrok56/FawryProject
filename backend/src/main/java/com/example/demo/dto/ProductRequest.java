package com.example.demo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

// ProductRequest.java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    private String externalId;

    @NotBlank(message = "Product name is required")
    private String name;

    private String category;
    private String brand;
    private String description;
    private String imageUrl;

    @DecimalMin(value = "0.0", inclusive = false, message = "Calories must be greater than 0")
    private BigDecimal calories;

    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private BigDecimal price;

    private Double protein;
    private Double carbs;
    private Double fat;
}

