package com.smarterp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Employee Entity - Represents company employees
 * 
 * This entity stores employee information including personal details,
 * designation, department, and salary information.
 * 
 * Used in the Employee Management module.
 */
@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    /**
     * Primary Key - Auto-generated employee ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Employee's full name
     */
    @Column(nullable = false, length = 100)
    private String name;

    /**
     * Employee's email address (must be unique)
     */
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    /**
     * Employee's phone number
     */
    @Column(nullable = false, length = 15)
    private String phone;

    /**
     * Employee's job title/designation
     * Example: Software Engineer, Manager, HR Executive
     */
    @Column(nullable = false, length = 100)
    private String designation;

    /**
     * Employee's department
     * Example: IT, HR, Sales, Finance
     */
    @Column(nullable = false, length = 100)
    private String department;

    /**
     * Employee's monthly salary
     * 
     * BigDecimal: Used for precise monetary calculations
     * precision = 10: Total number of digits
     * scale = 2: Digits after decimal point
     * Example: 12345678.90
     */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal salary;

    /**
     * Employee record creation timestamp
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Employee record last update timestamp
     */
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Set timestamps automatically before saving new employee
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Update timestamp automatically before updating employee
     * 
     * @PreUpdate: JPA lifecycle callback - runs before entity is updated
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
