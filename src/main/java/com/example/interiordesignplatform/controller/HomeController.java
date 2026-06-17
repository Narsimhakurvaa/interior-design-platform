package com.example.interiordesignplatform.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/login-page")
    public String login() {
        return "login";
    }

    @GetMapping("/register-page")
    public String register() {
        return "register";
    }

    @GetMapping("/dashboard-page")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/products-page")
    public String products() {
        return "products";
    }

    @GetMapping("/orders-page")
    public String orders() {
        return "orders";
    }

    @GetMapping("/recommendations-page")
    public String recommendations() {
        return "recommendations";
    }
}