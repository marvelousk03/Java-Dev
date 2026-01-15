package com.example.taskmanager.auth;

import com.example.taskmanager.user.User;
import com.example.taskmanager.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service // Business logic layer
@RequiredArgsConstructor
public class AuthService {

    // Access to users table
    private final UserRepository userRepository;

    // Encodes passwords using BCrypt
    private final PasswordEncoder passwordEncoder;

    // Register a new user
    public void register(AuthRequest request) {

        // Check if username already exists
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        // Create new user entity
        User user = new User();
        user.setUsername(request.getUsername());

        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Save user to database
        userRepository.save(user);
    }
}
