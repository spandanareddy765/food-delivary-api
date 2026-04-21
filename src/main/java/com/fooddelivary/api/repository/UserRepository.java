package com.fooddelivary.api.repository;

import com.fooddelivary.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * UserRepository - handles all database operations for User
 * Extends JpaRepository which gives us built-in CRUD operations
 * No need to write SQL manually - Spring Data JPA handles it
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find a user by their email address
     * Used during login to check if user exists
     * @param email - the email to search for
     * @return Optional<User> - contains user if found, empty if not
     */
    Optional<User> findByEmail(String email);

    /**
     * Check if email is already registered
     * Used during registration to prevent duplicate accounts
     * @param email - the email to check
     * @return true if email exists, false if not
     */
    boolean existsByEmail(String email);
}