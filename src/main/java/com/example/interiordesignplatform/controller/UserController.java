package com.example.interiordesignplatform.controller;

import com.example.interiordesignplatform.dto.LoginRequest;
import com.example.interiordesignplatform.dto.LoginResponse;
import com.example.interiordesignplatform.entity.User;
import com.example.interiordesignplatform.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User registerUser(
            @RequestBody User user) {

        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        return userService.login(request);
    }

    @GetMapping("/{email}")
    public User getUserByEmail(
            @PathVariable String email) {

        return userService.getUserByEmail(email);
    }
}