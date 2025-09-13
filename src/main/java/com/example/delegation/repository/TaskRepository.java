package com.example.delegation.repository;

import com.example.delegation.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(String status);
    List<Task> findByStatusAndDueAtBefore(String status, Instant time);
}
