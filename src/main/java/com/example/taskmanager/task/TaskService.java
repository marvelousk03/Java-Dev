package com.example.taskmanager.task;

import com.example.taskmanager.user.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Marks this class as a service (business logic layer)
public class TaskService {

    private final TaskRepository taskRepository;

    // Constructor injection
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Create a new task and assign it to a user
     */
    public Task create(Task task, User user) {
        task.setUser(user); // Link task to logged-in user
        return taskRepository.save(task);
    }

    /**
     * Retrieve all tasks for a specific user
     */
    public List<Task> getAll(User user) {
        return taskRepository.findByUserId(user.getId());
    }

    /**
     * Update an existing task
     */
    public Task update(Long id, Task updatedTask) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(updatedTask.getTitle());
        task.setCompleted(updatedTask.isCompleted());

        return taskRepository.save(task);
    }

    /**
     * Delete a task by ID
     */
    public void delete(Long id) {
        taskRepository.deleteById(id);
    }
}
