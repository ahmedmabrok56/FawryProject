package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

// ShoppingListResponse.java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShoppingListResponse {
    private Long id;
    private Long userId;
    private String userName;
    private String name;
    private List<ShoppingListItemResponse> items;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
