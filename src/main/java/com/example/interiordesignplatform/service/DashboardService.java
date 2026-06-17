package com.example.interiordesignplatform.service;

import com.example.interiordesignplatform.dto.DashboardDTO;
import com.example.interiordesignplatform.repository.DesignProjectRepository;
import com.example.interiordesignplatform.repository.OrderRepository;
import com.example.interiordesignplatform.repository.ProductRepository;
import com.example.interiordesignplatform.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final DesignProjectRepository designProjectRepository;
    private final OrderRepository orderRepository;

    public DashboardService(
            UserRepository userRepository,
            ProductRepository productRepository,
            DesignProjectRepository designProjectRepository,
            OrderRepository orderRepository) {

        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.designProjectRepository = designProjectRepository;
        this.orderRepository = orderRepository;
    }

    public DashboardDTO getDashboardStats() {

        Double revenue =
                orderRepository.getTotalRevenue();

        return new DashboardDTO(
                userRepository.count(),
                productRepository.count(),
                designProjectRepository.count(),
                orderRepository.count(),
                revenue
        );
    }
}