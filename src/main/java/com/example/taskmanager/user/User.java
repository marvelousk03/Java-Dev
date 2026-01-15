package com.example.taskmanager.user;

import com.example.taskmanager.task.Task;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity // Marks this class as a JPA entity (mapped to a database table)
@Getter @Setter // Lombok generates getters and setters
@NoArgsConstructor // Lombok generates a no-args constructor
@AllArgsConstructor // Lombok generates an all-args constructor
@Table(name = "users") // Maps this entity to the "users" table
public class User {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Username must be unique
    @Column(unique = true)
    private String username;

    // Stores the BCrypt-hashed password
    private String password;

    // One user can have many tasks
    // mappedBy = "user" refers to the "user" field in the Task entity
    // cascade = ALL ensures tasks are saved/deleted with the user
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Task> tasks;
}
