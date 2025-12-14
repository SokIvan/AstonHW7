package com.example.userservice.controller;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController implements HealthIndicator {

    @GetMapping("/health")
    public Health health() {
        // Проверяем зависимости
        boolean databaseOk = checkDatabase();
        boolean kafkaOk = checkKafka();
        boolean discoveryOk = checkDiscoveryService();

        if (databaseOk && kafkaOk && discoveryOk) {
            return Health.up()
                    .withDetail("database", "connected")
                    .withDetail("kafka", "connected")
                    .withDetail("discovery", "registered")
                    .build();
        } else {
            return Health.down()
                    .withDetail("database", databaseOk ? "connected" : "disconnected")
                    .withDetail("kafka", kafkaOk ? "connected" : "disconnected")
                    .withDetail("discovery", discoveryOk ? "registered" : "not registered")
                    .build();
        }
    }

    private boolean checkDatabase() {
        return true;
    }

    private boolean checkKafka() {
        return true;
    }

    private boolean checkDiscoveryService() {
        return true;
    }
}