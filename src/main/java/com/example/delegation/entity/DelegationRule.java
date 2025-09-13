package com.example.delegation.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "delegation_rule")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DelegationRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromDesignation;
    private String toDesignation;

    @Column(columnDefinition = "TEXT")
    private String conditionJson;

    private boolean active = true;
}
