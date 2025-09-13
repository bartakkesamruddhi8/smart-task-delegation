package com.example.delegation.repository;

import com.example.delegation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findFirstByDesignationAndEnabledTrue(String designation);
}
