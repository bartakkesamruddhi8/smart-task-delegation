package com.example.delegation.service;

import com.example.delegation.entity.Task;
import com.example.delegation.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
@RequiredArgsConstructor
public class EscalationScheduler {
    private final TaskRepository taskRepo;
    private final DelegationEngineService delegationEngine;

    // run every 1 minute for demo; adjust as needed
    @Scheduled(fixedRateString = "60000")
    public void checkSla() {
        Instant now = Instant.now();
        List<Task> overdue = taskRepo.findByStatusAndDueAtBefore("PENDING", now);
        for (Task t : overdue) {
            t.setStatus("ESCALATED");
            var newAssignee = delegationEngine.determineAssignee(t.getCreatedBy());
            newAssignee.ifPresent(u -> t.setAssignedTo(u.getId()));
            taskRepo.save(t);
        }
    }
}
