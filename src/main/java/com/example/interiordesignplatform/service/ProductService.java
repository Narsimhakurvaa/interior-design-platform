package com.example.interiordesignplatform.service;

import com.example.interiordesignplatform.entity.Product;
import com.example.interiordesignplatform.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(
            ProductRepository productRepository) {

        this.productRepository = productRepository;
    }

    // Get All Products

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get Product By Id

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElse(null);
    }

    // Add Product

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Update Product

    public Product updateProduct(
            Long id,
            Product product) {

        Product existingProduct =
                productRepository.findById(id)
                        .orElse(null);

        if (existingProduct != null) {

            existingProduct.setName(product.getName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setCategory(product.getCategory());
            existingProduct.setImageUrl(product.getImageUrl());
            existingProduct.setStock(product.getStock());

            return productRepository.save(existingProduct);
        }

        return null;
    }

    // Delete Product

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Search Product

    public List<Product> searchProducts(
            String keyword) {

        return productRepository
                .findByNameContainingIgnoreCase(
                        keyword
                );
    }

    // Category Filter

    public List<Product> getProductsByCategory(
            String category) {

        return productRepository
                .findByCategory(category);
    }

    // Pagination

    public Page<Product> getProductsPaginated(
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(page, size);

        return productRepository.findAll(pageable);
    }

    // Low Stock Products

    public List<Product> getLowStockProducts() {

        return productRepository
                .findByStockLessThanEqual(5);
    }

    // Sort Ascending

    public List<Product> sortProducts(
            String field) {

        return productRepository.findAll(
                Sort.by(field)
        );
    }

    // Sort Descending

    public List<Product> sortProductsDesc(
            String field) {

        return productRepository.findAll(
                Sort.by(field)
                        .descending()
        );
    }
}