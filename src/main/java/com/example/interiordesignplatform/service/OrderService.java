package com.example.interiordesignplatform.service;

import com.example.interiordesignplatform.entity.Order;
import com.example.interiordesignplatform.entity.OrderStatus;
import com.example.interiordesignplatform.entity.Product;
import com.example.interiordesignplatform.repository.OrderRepository;
import com.example.interiordesignplatform.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final ProductRepository productRepository;

    public OrderService(
            OrderRepository repository,
            ProductRepository productRepository) {

        this.repository = repository;
        this.productRepository = productRepository;
    }

    // Place Order

    public Order placeOrder(Order order) {

        Product product =
                productRepository.findAll()
                        .stream()
                        .filter(p ->
                                p.getName().equalsIgnoreCase(
                                        order.getProductName()
                                ))
                        .findFirst()
                        .orElse(null);

        if (product == null) {

            throw new RuntimeException(
                    "Product Not Found"
            );
        }

        if (product.getStock() == null ||
                product.getStock() < order.getQuantity()) {

            throw new RuntimeException(
                    "Insufficient Stock Available"
            );
        }

        // Reduce Stock

        product.setStock(
                product.getStock()
                        - order.getQuantity()
        );

        productRepository.save(product);

        order.setOrderStatus(
                OrderStatus.PLACED
        );

        return repository.save(order);
    }

    // Get All Orders

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    // Get Order By Id

    public Order getOrderById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update Order Status

    public Order updateOrderStatus(
            Long id,
            OrderStatus status) {

        Order order =
                repository.findById(id)
                        .orElse(null);

        if (order != null) {

            order.setOrderStatus(status);

            return repository.save(order);
        }

        return null;
    }

    // Delete Order

    public void deleteOrder(Long id) {
        repository.deleteById(id);
    }
}