package com.example.interiordesignplatform.service;

import com.example.interiordesignplatform.dto.LoginRequest;
import com.example.interiordesignplatform.dto.LoginResponse;
import com.example.interiordesignplatform.entity.User;
import com.example.interiordesignplatform.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public UserService(
            UserRepository userRepository,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public User registerUser(User user) {

        User existingUser =
                userRepository.findByEmail(user.getEmail());

        if (existingUser != null) {
            return existingUser;
        }

        user.setPassword(
                encoder.encode(user.getPassword())
        );

        return userRepository.save(user);
    }

    public User getUserByEmail(String email) {

        return userRepository.findByEmail(email);
    }

    public LoginResponse login(LoginRequest request) {

        User user =
                userRepository.findByEmail(
                        request.getEmail()
                );

        if (user == null) {

            return new LoginResponse(
                    "User Not Found"
            );
        }

        boolean passwordMatched =
                encoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!passwordMatched) {

            return new LoginResponse(
                    "Invalid Password"
            );
        }

        String token =
                jwtService.generateToken(
                        user.getEmail()
                );

        return new LoginResponse(
                "Login Successful",
                token
        );
    }
}