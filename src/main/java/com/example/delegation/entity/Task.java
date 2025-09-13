package com.example.delegation.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Long createdBy;
    private Long assignedTo;
    private String status; // PENDING, APPROVED, REJECTED, ESCALATED
    private String priority;

    private Instant createdAt;
    private Instant dueAt;
    private Integer slaMinutes;
}
