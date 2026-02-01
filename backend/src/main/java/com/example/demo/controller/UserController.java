package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.ProductResponse;
import com.example.demo.dto.ShoppingListResponse;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.ProductService;
import com.example.demo.service.ShoppingListService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final ProductService productService;
    private final ShoppingListService shoppingListService;

    // ============ Products ============

    @GetMapping("/products")
    public ResponseEntity<ApiResponse<Page<ProductResponse>>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductResponse> products = productService.getAllProducts(pageable);
        return ResponseEntity.ok(ApiResponse.success("Products fetched successfully", products));
    }

    @GetMapping("/products/search")
    public ResponseEntity<ApiResponse<Page<ProductResponse>>> searchProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ProductResponse> products = productService.searchProducts(name, category, pageable);
        return ResponseEntity.ok(ApiResponse.success("Products fetched successfully", products));
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(@PathVariable Long id) {
        ProductResponse product = productService.getProductById(id);
        return ResponseEntity.ok(ApiResponse.success("Product fetched successfully", product));
    }

    // ============ Shopping Lists ============

    @PostMapping("/shopping-lists")
    public ResponseEntity<ApiResponse<ShoppingListResponse>> createShoppingList(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "My Shopping List") String name) {
        ShoppingListResponse list = shoppingListService.createShoppingList(userId, name);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Shopping list created successfully", list));
    }

    @GetMapping("/shopping-lists")
    public ResponseEntity<ApiResponse<List<ShoppingListResponse>>> getUserShoppingLists(
            @RequestParam Long userId) {
        List<ShoppingListResponse> lists = shoppingListService.getUserShoppingLists(userId);
        return ResponseEntity.ok(ApiResponse.success("Shopping lists fetched successfully", lists));
    }

    @GetMapping("/shopping-lists/{listId}")
    public ResponseEntity<ApiResponse<ShoppingListResponse>> getShoppingListById(
            @PathVariable Long listId,
            @RequestParam Long userId) {
        ShoppingListResponse list = shoppingListService.getShoppingListById(listId, userId);
        return ResponseEntity.ok(ApiResponse.success("Shopping list fetched successfully", list));
    }

    @PostMapping("/shopping-lists/{listId}/items")
    public ResponseEntity<ApiResponse<ShoppingListResponse>> addItemToList(
            @PathVariable Long listId,
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestParam(defaultValue = "1") Integer quantity) {
        ShoppingListResponse list = shoppingListService.addItemToList(listId, userId, productId, quantity);
        return ResponseEntity.ok(ApiResponse.success("Item added to shopping list", list));
    }

    @PutMapping("/shopping-lists/{listId}/items/{itemId}")
    public ResponseEntity<ApiResponse<ShoppingListResponse>> updateItemQuantity(
            @PathVariable Long listId,
            @PathVariable Long itemId,
            @RequestParam Long userId,
            @RequestParam Integer quantity) {
        ShoppingListResponse list = shoppingListService.updateItemQuantity(listId, userId, itemId, quantity);
        return ResponseEntity.ok(ApiResponse.success("Item quantity updated", list));
    }

    @DeleteMapping("/shopping-lists/{listId}/items/{productId}")
    public ResponseEntity<ApiResponse<Void>> removeItemFromList(
            @PathVariable Long listId,
            @PathVariable Long productId,
            @RequestParam Long userId) {
        shoppingListService.removeItemFromList(listId, userId, productId);
        return ResponseEntity.ok(ApiResponse.success("Item removed from shopping list", null));
    }

    @DeleteMapping("/shopping-lists/{listId}")
    public ResponseEntity<ApiResponse<Void>> deleteShoppingList(
            @PathVariable Long listId,
            @RequestParam Long userId) {
        shoppingListService.deleteShoppingList(listId, userId);
        return ResponseEntity.ok(ApiResponse.success("Shopping list deleted", null));
    }
}