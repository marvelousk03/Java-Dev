package com.example.taskmanager.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController // Exposes REST endpoints
@RequestMapping("/auth") // Base URL for authentication endpoints
@RequiredArgsConstructor // Lombok generates constructor for final fields
public class AuthController {

    // Handles username/password authentication
    private final AuthenticationManager authenticationManager;

    // Utility for generating and validating JWT tokens
    private final JwtUtil jwtUtil;

    // Loads user details from the database
    private final UserDetailsServiceImpl userDetailsService;

    // Handles user registration logic
    private final AuthService authService;

    // Register a new user
    @PostMapping("/register")
    public void register(@RequestBody AuthRequest request) {
        authService.register(request);
    }

    // Login endpoint
    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        // Authenticate username and password
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // Load authenticated user details
        var userDetails =
                userDetailsService.loadUserByUsername(request.getUsername());

        // Generate JWT token
        String token = jwtUtil.generateToken(userDetails);

        // Return token to client
        return new AuthResponse(token);
    }
}
