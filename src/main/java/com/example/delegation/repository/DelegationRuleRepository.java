package com.example.delegation.repository;

import com.example.delegation.entity.DelegationRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DelegationRuleRepository extends JpaRepository<DelegationRule, Long> {
    List<DelegationRule> findByFromDesignationAndActiveTrue(String fromDesignation);
}
