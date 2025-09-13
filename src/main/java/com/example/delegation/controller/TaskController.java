package com.example.delegation.controller;

import com.example.delegation.entity.Task;
import com.example.delegation.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task saved = taskService.createTask(task);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<Task> approve(@PathVariable Long id, @RequestParam Long approverId) {
        Task t = taskService.approveTask(id, approverId);
        return ResponseEntity.ok(t);
    }
}
