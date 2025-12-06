package com.smarterp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Application Class for SmartERP System
 * 
 * @SpringBootApplication is a convenience annotation that combines:
 * - @Configuration: Tags the class as a source of bean definitions
 * - @EnableAutoConfiguration: Tells Spring Boot to auto-configure based on dependencies
 * - @ComponentScan: Tells Spring to scan for components in this package and sub-packages
 * 
 * This is the entry point of the application.
 * 
 * @author SmartERP Team
 * @version 1.0
 */
@SpringBootApplication
public class SmartErpApplication {

    /**
     * Main method - Entry point of the Spring Boot application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Start the Spring Boot application
        SpringApplication.run(SmartErpApplication.class, args);
        
        System.out.println("\n========================================");
        System.out.println("🚀 SmartERP Application Started!");
        System.out.println("📍 Access the application at: http://localhost:8080");
        System.out.println("🔐 Default Login Credentials:");
        System.out.println("   Admin - Username: admin, Password: admin123");
        System.out.println("   User  - Username: user, Password: user123");
        System.out.println("========================================\n");
    }
}
