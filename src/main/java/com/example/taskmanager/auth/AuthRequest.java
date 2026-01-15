package com.example.taskmanager.auth;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// DTO for login and registration requests
public class AuthRequest {

    // Username sent from client
    private String username;

    // Password sent from client
    private String password;
}
