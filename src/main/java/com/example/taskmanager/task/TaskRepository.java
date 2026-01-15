package com.example.taskmanager.task;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// Repository interface for Task entity
// JpaRepository provides CRUD operations automatically
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Custom query to find all tasks belonging to a specific user
    List<Task> findByUserId(Long userId);
}
