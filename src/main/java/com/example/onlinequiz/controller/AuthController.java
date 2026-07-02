package com.example.onlinequiz.controller; // package for web controllers that handle HTTP requests

import com.example.onlinequiz.model.User; // Import the User entity used for registration and login
import com.example.onlinequiz.repository.UserRepository; // Import repository to access user data
import org.springframework.http.ResponseEntity; // ResponseEntity wraps HTTP responses with status codes
import org.springframework.web.bind.annotation.PostMapping; // Maps POST HTTP requests to methods
import org.springframework.web.bind.annotation.RequestBody; // Binds request JSON to method parameters
import org.springframework.web.bind.annotation.RequestMapping; // Base path for controller endpoints
import org.springframework.web.bind.annotation.RestController; // Marks this class as a REST controller

@RestController // Controller that returns JSON responses directly
@RequestMapping("/api/auth") // Base URI for authentication routes
public class AuthController {

    private final UserRepository userRepository; // Repository dependency for user persistence

    public AuthController(UserRepository userRepository) {
        // Constructor injection ensures the repository is available to the controller
        this.userRepository = userRepository;
    }

    @PostMapping("/register") // Defines POST /api/auth/register endpoint
    public ResponseEntity<String> register(@RequestBody User user) {
        // Receives a JSON body for a new user registration
        if (userRepository.findByUsername(user.getUsername()) != null) {
            // If a user with the same username already exists, return conflict
            return ResponseEntity.badRequest().body("Username already exists");
        }
        userRepository.save(user); // Save the new user to the database
        return ResponseEntity.ok("Registration successful"); // Send success response
    }

    @PostMapping("/login") // Defines POST /api/auth/login endpoint
    public ResponseEntity<String> login(@RequestBody User user) {
        // Receives a JSON body for login credentials
        User existing = userRepository.findByUsername(user.getUsername());
        if (existing == null) {
            // No user found with the provided username
            return ResponseEntity.badRequest().body("Invalid username or password");
        }
        if (!existing.getPassword().equals(user.getPassword())) {
            // Password mismatch returns an error response
            return ResponseEntity.badRequest().body("Invalid username or password");
        }
        return ResponseEntity.ok("Login successful"); // Return success response when credentials match
    }
}
