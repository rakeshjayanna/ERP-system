package com.erp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ErpApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(ErpApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("✓ ERP System Started Successfully!");
        System.out.println("✓ Server running on: http://localhost:8080");
        System.out.println("========================================\n");
    }
}
