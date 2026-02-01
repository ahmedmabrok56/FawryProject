package com.example.demo.service;

import com.example.demo.dto.ExternalApiProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExternalApiService {

    private final RestTemplate restTemplate;
    private static final String BASE_URL = "https://www.themealdb.com/api/json/v1/1";

    public List<ExternalApiProductResponse> searchMeals(String keyword) {
        String url = BASE_URL + "/search.php?s=" + keyword;
        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            List<Map<String, Object>> meals = (List<Map<String, Object>>) response.get("meals");

            if (meals == null) {
                return new ArrayList<>();
            }

            return meals.stream()
                    .map(this::mapToExternalProduct)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch meals from external API");
        }
    }

    public List<ExternalApiProductResponse> getMealsByCategory(String category) {
        String url = BASE_URL + "/filter.php?c=" + category;
        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            List<Map<String, Object>> meals = (List<Map<String, Object>>) response.get("meals");

            if (meals == null) {
                return new ArrayList<>();
            }

            return meals.stream()
                    .map(this::mapToExternalProduct)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch meals from external API");
        }
    }

    private ExternalApiProductResponse mapToExternalProduct(Map<String, Object> meal) {
        ExternalApiProductResponse product = new ExternalApiProductResponse();
        product.setIdMeal((String) meal.get("idMeal"));
        product.setStrMeal((String) meal.get("strMeal"));
        product.setStrCategory((String) meal.get("strCategory"));
        product.setStrArea((String) meal.get("strArea"));
        product.setStrInstructions((String) meal.get("strInstructions"));
        product.setStrMealThumb((String) meal.get("strMealThumb"));
        return product;
    }
}


