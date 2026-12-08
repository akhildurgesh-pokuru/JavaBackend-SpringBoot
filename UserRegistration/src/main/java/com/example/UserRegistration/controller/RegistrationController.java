/*
 * Create a user registration REST API using Spring Boot.
 * Validate first name, last name, email, phone and password
 * using regular expressions before accepting registration.
 */

package com.example.userregistration.controller;

import com.example.userregistration.model.User;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.regex.Pattern;

@RestController
public class RegistrationController {

    // Regular expressions for validation
    private static final String NAME_REGEX =
            "^[A-Z][a-zA-Z]{2,}$";

    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    private static final String PHONE_REGEX =
            "^[6-9][0-9]{9}$";

    private static final String PASSWORD_REGEX =
            "^(?=\\S{8,}$)(?=.*[A-Z])(?=.*[0-9])"
            + "[a-zA-Z0-9]*[^a-zA-Z0-9\\s][a-zA-Z0-9]*$";

    // Common method to validate a field
    private boolean isValid(String regex, String value) {

        return value != null &&
                Pattern.matches(regex, value);
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody User user) {

        // Validate first name
        if (!isValid(NAME_REGEX, user.getFirstName())) {
            return ResponseEntity.badRequest()
                    .body("Invalid First Name");
        }

        // Validate last name
        if (!isValid(NAME_REGEX, user.getLastName())) {
            return ResponseEntity.badRequest()
                    .body("Invalid Last Name");
        }

        // Validate email
        if (!isValid(EMAIL_REGEX, user.getEmail())) {
            return ResponseEntity.badRequest()
                    .body("Invalid Email");
        }

        // Validate phone number
        if (!isValid(PHONE_REGEX, user.getPhone())) {
            return ResponseEntity.badRequest()
                    .body("Invalid Phone Number");
        }

        // Validate password
        if (!isValid(PASSWORD_REGEX, user.getPassword())) {
            return ResponseEntity.badRequest()
                    .body("Invalid Password");
        }

        // All fields passed validation
        return ResponseEntity.ok(
                "Registration Details Validated Successfully");
    }
}