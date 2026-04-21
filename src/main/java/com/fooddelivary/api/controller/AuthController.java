package com.fooddelivary.api.controller;

import com.fooddelivary.api.dto.UserDto;
import com.fooddelivary.api.model.OtpEntry;
import com.fooddelivary.api.model.User;
import com.fooddelivary.api.repository.OtpRepository;
import com.fooddelivary.api.repository.UserRepository;
import com.fooddelivary.api.service.AuthService;
import com.fooddelivary.api.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * AuthController - handles all authentication related API endpoints
 * Base URL: /api/auth
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserRepository userRepository;

    /**
     * Register a new user
     * POST /api/auth/register
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDto userDto) {
        try {
            User user = authService.register(userDto);

            Map<String, Object> response = new HashMap<>();
            response.put("message", "User registered successfully!");
            response.put("userId", user.getId());
            response.put("name", user.getName());
            response.put("email", user.getEmail());
            response.put("role", user.getRole());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    /**
     * Login existing user with email + password
     * POST /api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDto userDto) {
        try {
            User user = authService.login(userDto.getEmail(), userDto.getPassword());

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Login successful!");
            response.put("userId", user.getId());
            response.put("name", user.getName());
            response.put("email", user.getEmail());
            response.put("role", user.getRole());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    /**
     * Send OTP to email
     * POST /api/auth/send-otp
     */
    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        if (email == null || email.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email is required"));
        }
        try {
            String otp = String.format("%06d", new Random().nextInt(1000000));

            OtpEntry otpEntry = new OtpEntry();
            otpEntry.setEmail(email);
            otpEntry.setOtp(otp);
            otpEntry.setExpiresAt(LocalDateTime.now().plusMinutes(10));
            otpEntry.setIsUsed(false);
            otpRepository.save(otpEntry);

            emailService.sendOtpEmail(email, otp);

            return ResponseEntity.ok(Map.of("message", "OTP sent to " + email));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to send OTP: " + e.getMessage()));
        }
    }

    /**
     * Verify OTP and log the user in
     * POST /api/auth/verify-otp
     */
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String otp = body.get("otp");

        try {
            OtpEntry otpEntry = otpRepository.findTopByEmailAndIsUsedFalseOrderByIdDesc(email)
                    .orElseThrow(() -> new RuntimeException("No valid OTP found. Please request a new one."));

            if (!otpEntry.getOtp().equals(otp)) {
                return ResponseEntity.badRequest().body(Map.of("error", "Invalid OTP. Please try again."));
            }

            if (otpEntry.getExpiresAt().isBefore(LocalDateTime.now())) {
                return ResponseEntity.badRequest().body(Map.of("error", "OTP has expired. Please request a new one."));
            }

            otpEntry.setIsUsed(true);
            otpRepository.save(otpEntry);

            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("No account found with this email."));

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Login successful!");
            response.put("userId", user.getId());
            response.put("name", user.getName());
            response.put("email", user.getEmail());
            response.put("role", user.getRole());

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
