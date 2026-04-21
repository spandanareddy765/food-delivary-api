package com.fooddelivary.api.dto;

import lombok.Data;

/**
 * UserDto - Data Transfer Object for user registration and login
 * Used to receive data from frontend requests
 * We use DTO to avoid exposing the actual User entity directly
 */
@Data
public class UserDto {

    // Full name - required for registration
    private String name;

    // Email - required for both registration and login
    private String email;

    // Password - required for both registration and login
    private String password;

    // Phone number - required for registration
    private String phone;

    // Role - CUSTOMER (default) or OWNER
    private String role;
}