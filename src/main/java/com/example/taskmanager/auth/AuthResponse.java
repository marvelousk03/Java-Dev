package com.example.taskmanager.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
// DTO returned after successful login
public class AuthResponse {

    // JWT token
    private String token;
}
