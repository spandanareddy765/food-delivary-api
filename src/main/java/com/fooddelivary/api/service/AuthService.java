package com.fooddelivary.api.service;

import com.fooddelivary.api.dto.UserDto;
import com.fooddelivary.api.model.User;
import com.fooddelivary.api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * AuthService - handles all business logic for user authentication
 * Responsible for registering new users and validating login credentials
 */
@Service
public class AuthService {

    // Repository to interact with users table in database
    @Autowired
    private UserRepository userRepository;

    // Password encoder to hash passwords before saving
    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Register a new user
     * Checks if email already exists, encrypts password, then saves to DB
     * @param userDto - user data from frontend
     * @return saved User object
     */
    public User register(UserDto userDto) {

        // Check if email is already registered
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }

        // Create new user and set fields
        User user = new User();
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPhone(userDto.getPhone());

        // Encrypt password before saving - never save plain text
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        // Set role if provided, otherwise default to CUSTOMER
        if (userDto.getRole() != null && userDto.getRole().equals("OWNER")) {
            user.setRole("OWNER");
        }

        // Save user to database and return
        return userRepository.save(user);
    }

    /**
     * Login - validate user credentials
     * @param email - user email
     * @param password - plain text password from frontend
     * @return User object if valid credentials
     */
    public User login(String email, String password) {

        // Find user by email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // Compare entered password with encrypted password in DB
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password!");
        }

        return user;
    }
}