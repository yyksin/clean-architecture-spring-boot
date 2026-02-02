package com.example.cleanarch.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Main Spring Boot Application
 * This is the entry point of the application
 */
@SpringBootApplication
@ComponentScan(basePackages = {
    "com.example.cleanarch.application",
    "com.example.cleanarch.infrastructure"
})
@EntityScan(basePackages = "com.example.cleanarch.infrastructure.persistence.entity")
@EnableJpaRepositories(basePackages = "com.example.cleanarch.infrastructure.persistence.repository")
@EnableAsync
public class CleanArchitectureApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(CleanArchitectureApplication.class, args);
    }
}
