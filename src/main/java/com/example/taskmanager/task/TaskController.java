package com.example.taskmanager.task;

import com.example.taskmanager.user.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Marks this class as a REST controller
@RequestMapping("/tasks") // Base URL for all task-related endpoints
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    // Constructor injection
    public TaskController(TaskService taskService, UserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

    // Create a new task for the logged-in user
    @PostMapping
    public Task create(Authentication auth, @RequestBody Task task) {
        // auth.getName() returns the username from JWT
        return taskService.create(
                task,
                userService.getByUsername(auth.getName())
        );
    }

    // Get all tasks for the logged-in user
    @GetMapping
    public List<Task> getAll(Authentication auth) {
        return taskService.getAll(
                userService.getByUsername(auth.getName())
        );
    }

    // Update an existing task by ID
    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task) {
        return taskService.update(id, task);
    }

    // Delete a task by ID
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        taskService.delete(id);
    }
}
