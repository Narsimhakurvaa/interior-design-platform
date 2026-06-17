package com.example.interiordesignplatform.controller;

import com.example.interiordesignplatform.entity.Product;
import com.example.interiordesignplatform.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(
            ProductService productService) {

        this.productService = productService;
    }

    // Get All Products

    @GetMapping
    public List<Product> getAllProducts() {

        return productService
                .getAllProducts();
    }

    // Get Product By Id

    @GetMapping("/{id}")
    public Product getProductById(
            @PathVariable Long id) {

        return productService
                .getProductById(id);
    }

    // Add Product

    @PostMapping
    public Product addProduct(
            @RequestBody Product product) {

        return productService
                .saveProduct(product);
    }

    // Update Product

    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {

        return productService
                .updateProduct(id, product);
    }

    // Delete Product

    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);

        return "Product Deleted Successfully";
    }

    // Search Products

    @GetMapping("/search")
    public List<Product> searchProducts(
            @RequestParam String keyword) {

        return productService
                .searchProducts(keyword);
    }

    // Category Filter

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(
            @PathVariable String category) {

        return productService
                .getProductsByCategory(category);
    }

    // Pagination

    @GetMapping("/page")
    public Page<Product> getProductsPaginated(
            @RequestParam int page,
            @RequestParam int size) {

        return productService
                .getProductsPaginated(
                        page,
                        size
                );
    }

    // Low Stock Products

    @GetMapping("/low-stock")
    public List<Product> getLowStockProducts() {

        return productService
                .getLowStockProducts();
    }

    // Sort Ascending

    @GetMapping("/sort")
    public List<Product> sortProducts(
            @RequestParam String field) {

        return productService
                .sortProducts(field);
    }

    // Sort Descending

    @GetMapping("/sort-desc")
    public List<Product> sortProductsDesc(
            @RequestParam String field) {

        return productService
                .sortProductsDesc(field);
    }
}