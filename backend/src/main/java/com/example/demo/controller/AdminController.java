package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.ExternalApiProductResponse;
import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.ExternalApiService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final ProductService productService;
    private final ExternalApiService externalApiService;

    // ============ Users ============

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Integer id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody Map<String, String> updates) {
        return ResponseEntity.ok(userService.updateUser(id, updates));
    }

    // ============ External API ============

    @GetMapping("/external/search")
    public ResponseEntity<ApiResponse<List<ExternalApiProductResponse>>> searchExternalProducts(
            @RequestParam String keyword) {
        List<ExternalApiProductResponse> products = externalApiService.searchMeals(keyword);
        return ResponseEntity.ok(ApiResponse.success("Products fetched successfully", products));
    }

    @GetMapping("/external/category")
    public ResponseEntity<ApiResponse<List<ExternalApiProductResponse>>> getByCategory(
            @RequestParam String category) {
        List<ExternalApiProductResponse> products = externalApiService.getMealsByCategory(category);
        return ResponseEntity.ok(ApiResponse.success("Products fetched successfully", products));
    }

    // ============ Products ============

    @PostMapping("/products/from-external")
    public ResponseEntity<ApiResponse<ProductResponse>> addProductFromExternal(
            @RequestBody ExternalApiProductResponse externalProduct) {
        ProductResponse product = productService.addProductFromExternalApi(externalProduct);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Product added successfully", product));
    }

    @PostMapping("/products/bulk-import")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> bulkImportProducts(
            @RequestBody List<ExternalApiProductResponse> externalProducts) {
        List<ProductResponse> products = productService.addMultipleProducts(externalProducts);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(products.size() + " products added successfully", products));
    }

    @PostMapping("/products")
    public ResponseEntity<ApiResponse<ProductResponse>> addProduct(
            @Valid @RequestBody ProductRequest request) {
        ProductResponse product = productService.addProduct(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Product added successfully", product));
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request) {
        ProductResponse product = productService.updateProduct(id, request);
        return ResponseEntity.ok(ApiResponse.success("Product updated successfully", product));
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(ApiResponse.success("Product deleted successfully", null));
    }

    @PatchMapping("/products/{id}/approve")
    public ResponseEntity<ApiResponse<ProductResponse>> approveProduct(@PathVariable Long id) {
        ProductResponse product = productService.approveProduct(id);
        return ResponseEntity.ok(ApiResponse.success("Product approved successfully", product));
    }

    @GetMapping("/dashboard")
    public ResponseEntity<?> getAdminDashboard() {
        return ResponseEntity.ok(Map.of("message", "Welcome to Admin Dashboard!"));
    }
}