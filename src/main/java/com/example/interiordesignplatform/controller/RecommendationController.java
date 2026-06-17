package com.example.interiordesignplatform.controller;

import com.example.interiordesignplatform.entity.DesignPreference;
import com.example.interiordesignplatform.entity.Product;
import com.example.interiordesignplatform.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/design")
public class RecommendationController {

    private final ProductRepository productRepository;

    public RecommendationController(
            ProductRepository productRepository) {

        this.productRepository = productRepository;
    }

    @PostMapping("/recommend")
    public List<Product> recommendProducts(
            @RequestBody DesignPreference preference) {

        return productRepository
                .findByCategoryAndPriceLessThanEqual(
                        preference.getRoomType(),
                        preference.getBudget()
                );
    }
}