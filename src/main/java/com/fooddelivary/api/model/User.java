package com.fooddelivary.api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * User entity - represents a registered user in the system
 * This maps to the 'users' table in PostgreSQL
 */
@Data
@Entity
@Table(name = "users")
public class User {

    // Primary key - auto generated
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Full name of the user
    @Column(nullable = false)
    private String name;

    // Email used for login - must be unique
    @Column(nullable = false, unique = true)
    private String email;

    // Encrypted password (never store plain text)
    @Column(nullable = false)
    private String password;

    // Phone number for delivery contact
    @Column(nullable = false)
    private String phone;

    // User role - CUSTOMER or ADMIN
    @Column(nullable = false)
    private String role = "CUSTOMER";

    // Account creation timestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}