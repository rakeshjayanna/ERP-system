package com.smarterp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * User Entity - Represents system users (Admin/User roles)
 * 
 * This entity stores user credentials and roles for authentication.
 * Uses Spring Security for password encryption.
 * 
 * @Entity: Marks this class as a JPA entity (maps to database table)
 * @Table: Specifies the table name in database
 * @Data: Lombok annotation - generates getters, setters, toString, equals, hashCode
 * @NoArgsConstructor: Generates no-argument constructor
 * @AllArgsConstructor: Generates constructor with all fields
 */
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    /**
     * Primary Key - Auto-generated ID
     * 
     * @Id: Marks this field as primary key
     * @GeneratedValue: Auto-generates values
     * IDENTITY strategy: Uses database auto-increment
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Username for login (must be unique)
     * 
     * @Column: Specifies column properties
     * nullable = false: Cannot be null
     * unique = true: Must be unique across all users
     */
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    /**
     * Encrypted password
     * Stored as BCrypt hash by Spring Security
     */
    @Column(nullable = false)
    private String password;

    /**
     * User's full name
     */
    @Column(nullable = false, length = 100)
    private String fullName;

    /**
     * User's email address
     */
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    /**
     * User role (ADMIN or USER)
     * 
     * ADMIN: Full access - can create, edit, delete
     * USER: Read-only access - can only view data
     */
    @Column(nullable = false, length = 20)
    private String role;

    /**
     * Account status
     * true = active, false = disabled
     */
    @Column(nullable = false)
    private Boolean enabled = true;

    /**
     * Account creation timestamp
     * 
     * @Column(updatable = false): Prevents modification after creation
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Automatically set creation timestamp before persisting
     * 
     * @PrePersist: JPA lifecycle callback - runs before entity is saved
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
