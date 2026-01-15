package com.example.taskmanager.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Repository interface for User entity
// Provides CRUD operations automatically via JpaRepository
public interface UserRepository extends JpaRepository<User, Long> {

    // Custom query method to find a user by username
    // Returns Optional to safely handle "user not found" cases
    Optional<User> findByUsername(String username);
}
