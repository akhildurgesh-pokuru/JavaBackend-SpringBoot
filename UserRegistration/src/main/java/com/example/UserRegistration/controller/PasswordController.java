/*
 * Create a REST API to validate a password.
 * The password must have at least 8 characters, one uppercase
 * letter, one numeric digit and exactly one special character.
 */

package com.example.userregistration.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.regex.Pattern;

@RestController
public class PasswordController {

    @PostMapping("/validate/password")
    public ResponseEntity<String> validatePassword(
            @RequestBody String password) {

        // Rule 1: Minimum 8 characters
        String rule1 = "\\S{8,}";

        // Rule 2: At least one uppercase character
        String rule2 = ".*[A-Z].*";

        // Rule 3: At least one numeric digit
        String rule3 = ".*[0-9].*";

        // Rule 4: Exactly one special character
        String rule4 =
                "[a-zA-Z0-9]*[^a-zA-Z0-9\\s][a-zA-Z0-9]*";

        if (!Pattern.matches(rule1, password)) {

            return ResponseEntity.badRequest()
                    .body("Minimum 8 characters required; no spaces");
        }

        if (!Pattern.matches(rule2, password)) {

            return ResponseEntity.badRequest()
                    .body("At least one uppercase letter required");
        }

        if (!Pattern.matches(rule3, password)) {

            return ResponseEntity.badRequest()
                    .body("At least one numeric digit required");
        }

        if (!Pattern.matches(rule4, password)) {

            return ResponseEntity.badRequest()
                    .body("Exactly one special character required");
        }

        // All four rules are satisfied
        return ResponseEntity.ok("Valid Password");
    }
}