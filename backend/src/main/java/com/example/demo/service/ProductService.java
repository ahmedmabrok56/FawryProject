package com.example.demo.service;

import com.example.demo.dto.ExternalApiProductResponse;
import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.entity.Product;
import com.example.demo.mapper.ProductMapper;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        Page<Product> products = productRepository.findAll(pageable);
        return productMapper.toResponsePage(products);
    }

    public Page<ProductResponse> searchProducts(String name, String category, Pageable pageable) {
        Page<Product> products;

        if (name != null && category != null) {
            products = productRepository.findByNameContainingIgnoreCaseAndCategoryIgnoreCase(
                    name, category, pageable);
        } else if (name != null) {
            products = productRepository.findByNameContainingIgnoreCase(name, pageable);
        } else if (category != null) {
            products = productRepository.findByCategoryIgnoreCase(category, pageable);
        } else {
            products = productRepository.findAll(pageable);
        }

        return productMapper.toResponsePage(products);
    }

    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return productMapper.toResponse(product);
    }

    public ProductResponse addProduct(ProductRequest request) {
        Product product = productMapper.toEntity(request);
        Product saved = productRepository.save(product);
        return productMapper.toResponse(saved);
    }

    public ProductResponse addProductFromExternalApi(ExternalApiProductResponse external) {
        // Check if already exists
        Optional<Product> existing = productRepository.findByExternalId(external.getIdMeal());
        if (existing.isPresent()) {
            return productMapper.toResponse(existing.get());
        }

        Product product = productMapper.fromExternalApi(external);
        Product saved = productRepository.save(product);
        return productMapper.toResponse(saved);
    }

    public List<ProductResponse> addMultipleProducts(List<ExternalApiProductResponse> externalProducts) {
        List<Product> products = externalProducts.stream()
                .map(productMapper::fromExternalApi)
                .collect(Collectors.toList());

        List<Product> saved = productRepository.saveAll(products);
        return productMapper.toResponseList(saved);
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        productMapper.updateEntity(request, product);
        Product updated = productRepository.save(product);
        return productMapper.toResponse(updated);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found");
        }
        productRepository.deleteById(id);
    }

    public ProductResponse approveProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setIsApproved(true);
        Product updated = productRepository.save(product);
        return productMapper.toResponse(updated);
    }
}