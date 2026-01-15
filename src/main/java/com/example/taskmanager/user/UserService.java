package com.example.taskmanager.user;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service // Marks this class as a Spring service (business logic layer)
public class UserService {

    // Repository used to interact with the database
    private final UserRepository userRepository;

    // BCrypt password encoder for hashing and validating passwords
    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    // Constructor injection (best practice)
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Register a new user.
     * - Checks if username already exists
     * - Hashes the password
     * - Saves user to the database
     */
    public void register(String username, String password) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password)); // Hash password

        userRepository.save(user);
    }

    /**
     * Authenticate a user during login.
     * - Verifies user exists
     * - Compares raw password with hashed password
     */
    public void authenticate(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
    }

    /**
     * Fetch a user by username.
     * Used when loading the logged-in user.
     */
    public User getByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
