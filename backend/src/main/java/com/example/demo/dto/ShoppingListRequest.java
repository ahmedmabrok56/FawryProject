package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Shopping List Request
@Data
@NoArgsConstructor
@AllArgsConstructor
class ShoppingListRequest {

    @NotBlank(message = "List name is required")
    private String name;
}
