/*
 * Create a REST API to validate the user's name.
 * The name must start with a capital letter,
 * contain only alphabets and have at least 3 characters.
 */

package com.example.userregistration.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

@RestController
public class NameController {

    @GetMapping("/validate/name")
    public ResponseEntity<String> validateName(
            @RequestParam String name) {

        // Define regular expression for name validation
        String regex = "^[A-Z][a-zA-Z]{2,}$";

        // Compile the regex
        Pattern pattern = Pattern.compile(regex);

        // Match the input name against the regex
        Matcher matcher = pattern.matcher(name);

        // Check whether the entire name matches
        if (matcher.matches()) {
            return ResponseEntity.ok("Valid Name");
        }

        return ResponseEntity.badRequest()
                .body("Invalid Name");
    }
}