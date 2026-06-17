package com.example.interiordesignplatform.repository;

import com.example.interiordesignplatform.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String category);

    List<Product> findByCategoryAndPriceLessThanEqual(
            String category,
            Double price
    );

    List<Product> findByNameContainingIgnoreCase(
            String keyword
    );

    List<Product> findByStockLessThanEqual(
            Integer stock
    );
}