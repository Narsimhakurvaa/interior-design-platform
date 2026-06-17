package com.example.interiordesignplatform.dto;

public class DashboardDTO {

    private Long totalUsers;
    private Long totalProducts;
    private Long totalProjects;
    private Long totalOrders;
    private Double totalRevenue;

    public DashboardDTO() {
    }

    public DashboardDTO(Long totalUsers,
                        Long totalProducts,
                        Long totalProjects,
                        Long totalOrders,
                        Double totalRevenue) {

        this.totalUsers = totalUsers;
        this.totalProducts = totalProducts;
        this.totalProjects = totalProjects;
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
    }

    public Long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(Long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public Long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(Long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public Long getTotalProjects() {
        return totalProjects;
    }

    public void setTotalProjects(Long totalProjects) {
        this.totalProjects = totalProjects;
    }

    public Long getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(Long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(Double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}