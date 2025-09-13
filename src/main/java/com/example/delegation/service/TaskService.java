package com.example.delegation.service;

import com.example.delegation.entity.Task;
import com.example.delegation.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepo;
    private final DelegationEngineService delegationEngine;

    public Task createTask(Task task) {
        var assigneeOpt = delegationEngine.determineAssignee(task.getCreatedBy());
        assigneeOpt.ifPresent(u -> task.setAssignedTo(u.getId()));
        task.setStatus("PENDING");
        if (task.getCreatedAt() == null) task.setCreatedAt(Instant.now());
        return taskRepo.save(task);
    }

    public Task approveTask(Long taskId, Long approverId) {
        Task t = taskRepo.findById(taskId).orElseThrow();
        t.setStatus("APPROVED");
        return taskRepo.save(t);
    }
}
