package com.example.taskmanager.task;

import com.example.taskmanager.user.User;
import jakarta.persistence.*;
import lombok.*;

@Entity // Marks this class as a JPA entity (database table)
@Getter @Setter // Lombok generates getters and setters
@NoArgsConstructor // Lombok generates no-args constructor
@AllArgsConstructor // Lombok generates all-args constructor
public class Task {

    // Primary key for the task table
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Title or description of the task
    private String title;

    // Indicates whether the task is completed
    private boolean completed;

    // Many tasks belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id") // Foreign key column in task table
    private User user;
}
