package com.example.demo.mapper;

import com.example.demo.dto.ExternalApiProductResponse;
import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.entity.Product;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final ModelMapper modelMapper;

    // Product Entity -> ProductResponse
    public ProductResponse toResponse(Product product) {
        return modelMapper.map(product, ProductResponse.class);
    }

    // Page<Product> -> Page<ProductResponse>
    public Page<ProductResponse> toResponsePage(Page<Product> products) {
        return products.map(this::toResponse);
    }

    // List<Product> -> List<ProductResponse>
    public List<ProductResponse> toResponseList(List<Product> products) {
        return products.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ProductRequest -> Product Entity
    public Product toEntity(ProductRequest request) {
        Product product = modelMapper.map(request, Product.class);
        product.setIsApproved(false);
        return product;
    }

    // ExternalApiProductResponse -> Product Entity
    public Product fromExternalApi(ExternalApiProductResponse external) {
        Product product = new Product();
        product.setExternalId(external.getIdMeal());
        product.setName(external.getStrMeal());
        product.setCategory(external.getStrCategory());
        product.setBrand(external.getStrArea());
        product.setDescription(external.getStrInstructions());
        product.setImageUrl(external.getStrMealThumb());
        product.setIsApproved(true); // Auto-approve external products
        product.setPrice(BigDecimal.ZERO); // Default price
        product.setCalories(BigDecimal.ZERO);
        return product;
    }

    // Update Product Entity from ProductRequest
    public void updateEntity(ProductRequest request, Product product) {
        if (request.getName() != null) {
            product.setName(request.getName());
        }
        if (request.getCategory() != null) {
            product.setCategory(request.getCategory());
        }
        if (request.getBrand() != null) {
            product.setBrand(request.getBrand());
        }
        if (request.getDescription() != null) {
            product.setDescription(request.getDescription());
        }
        if (request.getImageUrl() != null) {
            product.setImageUrl(request.getImageUrl());
        }
        if (request.getCalories() != null) {
            product.setCalories(request.getCalories());
        }
        if (request.getPrice() != null) {
            product.setPrice(request.getPrice());
        }
        if (request.getProtein() != null) {
            product.setProtein(request.getProtein());
        }
        if (request.getCarbs() != null) {
            product.setCarbs(request.getCarbs());
        }
        if (request.getFat() != null) {
            product.setFat(request.getFat());
        }
    }
}