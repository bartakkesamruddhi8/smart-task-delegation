package com.example.delegation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SmartDelegationApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartDelegationApplication.class, args);
    }
}
