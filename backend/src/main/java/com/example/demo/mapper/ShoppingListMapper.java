package com.example.demo.mapper;

import com.example.demo.dto.ShoppingListItemResponse;
import com.example.demo.dto.ShoppingListResponse;
import com.example.demo.entity.ShoppingList;
import com.example.demo.entity.ShoppingListItem;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ShoppingListMapper {

    private final ModelMapper modelMapper;

    // ShoppingList -> ShoppingListResponse
    public ShoppingListResponse toResponse(ShoppingList shoppingList) {
        ShoppingListResponse response = new ShoppingListResponse();
        response.setId(shoppingList.getId());
        response.setUserId(shoppingList.getUser().getId().longValue());
        response.setUserName(shoppingList.getUser().getName());
        response.setName(shoppingList.getName());
        response.setCreatedAt(shoppingList.getCreatedAt());
        response.setUpdatedAt(shoppingList.getUpdatedAt());

        List<ShoppingListItemResponse> itemResponses = shoppingList.getItems().stream()
                .map(this::toItemResponse)
                .collect(Collectors.toList());
        response.setItems(itemResponses);

        return response;
    }

    // ShoppingListItem -> ShoppingListItemResponse
    public ShoppingListItemResponse toItemResponse(ShoppingListItem item) {
        ShoppingListItemResponse response = new ShoppingListItemResponse();
        response.setId(item.getId());
        response.setProductId(item.getProduct().getId());
        response.setProductName(item.getProduct().getName());
        response.setProductImageUrl(item.getProduct().getImageUrl());
        response.setProductPrice(item.getProduct().getPrice());
        response.setQuantity(item.getQuantity());

        // Calculate total price
        BigDecimal totalPrice = item.getProduct().getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()));
        response.setTotalPrice(totalPrice);
        response.setAddedAt(item.getAddedAt());

        return response;
    }

    // List<ShoppingList> -> List<ShoppingListResponse>
    public List<ShoppingListResponse> toResponseList(List<ShoppingList> shoppingLists) {
        return shoppingLists.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}