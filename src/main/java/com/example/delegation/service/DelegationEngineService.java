package com.example.delegation.service;

import com.example.delegation.entity.DelegationRule;
import com.example.delegation.entity.User;
import com.example.delegation.repository.DelegationRuleRepository;
import com.example.delegation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DelegationEngineService {
    private final DelegationRuleRepository ruleRepo;
    private final UserRepository userRepo;

    public Optional<User> determineAssignee(Long creatorUserId) {
        Optional<User> creatorOpt = userRepo.findById(creatorUserId);
        if (creatorOpt.isEmpty()) return Optional.empty();

        User creator = creatorOpt.get();
        String fromDesig = creator.getDesignation();

        List<DelegationRule> rules = ruleRepo.findByFromDesignationAndActiveTrue(fromDesig);
        for (DelegationRule r : rules) {
            String targetDesig = r.getToDesignation();
            Optional<User> assignee = userRepo.findFirstByDesignationAndEnabledTrue(targetDesig);
            if (assignee.isPresent()) return assignee;
        }

        Optional<User> fallback = userRepo.findFirstByDesignationAndEnabledTrue("Manager");
        return fallback;
    }
}
