package com.example.demo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String externalId;
    private String name;
    private String category;
    private String brand;
    private String description;
    private String imageUrl;
    private BigDecimal calories;
    private BigDecimal price;
    private Double protein;
    private Double carbs;
    private Double fat;
    private Boolean isApproved;
    private LocalDateTime createdAt;
}
