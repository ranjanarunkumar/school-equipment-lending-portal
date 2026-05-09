package com.school;

import com.school.database.DatabaseManager;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class EquipmentLendingApp {

    private static final Logger logger = LoggerFactory.getLogger(EquipmentLendingApp.class);

    @PostConstruct
    public void init() {
        try {
            DatabaseManager.createTables();
            logger.info("✓ Database initialized successfully!");
        } catch (Exception e) {
            logger.error("✗ Failed to initialize database: {}", e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SpringApplication.run(EquipmentLendingApp.class, args);
    }
}