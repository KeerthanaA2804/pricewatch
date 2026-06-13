package com.pricewatch.backend.service;

import com.pricewatch.backend.model.User;
import com.pricewatch.backend.repository.UserRepository;
import com.pricewatch.backend.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository,
                      PasswordEncoder passwordEncoder,
                      JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // Register new user
    public Map<String, String> register(User user) {
        Map<String, String> response = new HashMap<>();

        // Check if email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            response.put("error", "Email already exists!");
            return response;
        }

        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        response.put("message", "User registered successfully!");
        return response;
    }

    // Login user
    public Map<String, String> login(String email, String password) {
        Map<String, String> response = new HashMap<>();

        try {
            // Find user by email
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // Check password manually
            if (!passwordEncoder.matches(password, user.getPassword())) {
                response.put("error", "Invalid email or password!");
                return response;
            }

            // Generate JWT token
            String token = jwtUtil.generateToken(email);
            response.put("token", token);
            response.put("message", "Login successful!");

        } catch (Exception e) {
            response.put("error", "Invalid email or password!");
        }

        return response;
    }
}