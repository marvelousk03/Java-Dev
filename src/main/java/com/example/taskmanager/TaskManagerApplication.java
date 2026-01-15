package com.example.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// Entry point of the Spring Boot application
// Enables component scanning, autoconfiguration, and configuration support
public class TaskManagerApplication {

    public static void main(String[] args) {
        // Starts the Spring Boot application
        SpringApplication.run(TaskManagerApplication.class, args);
    }
}
