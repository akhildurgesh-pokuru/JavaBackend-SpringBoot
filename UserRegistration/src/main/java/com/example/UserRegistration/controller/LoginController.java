/*
 * Create a login API that accepts username and password.
 * Compare the received credentials with predefined values
 * and return an appropriate HTTP response.
 */

package com.example.userregistration.controller;

import com.example.userregistration.model.LoginRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
public class LoginController {

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody LoginRequest request) {

        // Predefined credentials
        String username = "admin";
        String password = "Admin@123";

        // Validate username and password
        if (username.equals(request.getUsername()) &&
            password.equals(request.getPassword())) {

            return ResponseEntity.ok("Login Successful");
        }

        // Return HTTP 401 for incorrect credentials
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Invalid Username or Password");
    }
}