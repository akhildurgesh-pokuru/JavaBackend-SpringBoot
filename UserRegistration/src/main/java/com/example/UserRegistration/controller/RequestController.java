/*
 * Create REST APIs to demonstrate HTTP request handling.
 * Accept query parameters, path variables, request headers
 * and request body using Spring Boot annotations.
 */

package com.example.userregistration.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class RequestController {

    // 1. Read query parameters
    @GetMapping("/greet")
    public String greet(
            @RequestParam String name,
            @RequestParam int age) {

        return "Hello " + name + ", Age: " + age;
    }

    // 2. Read path variable
    @GetMapping("/user/{id}")
    public String getUser(@PathVariable int id) {

        return "User ID: " + id;
    }

    // 3. Read request header
    @GetMapping("/header")
    public String readHeader(
            @RequestHeader("User-Agent") String userAgent) {

        return "User Agent: " + userAgent;
    }

    // 4. Read JSON request body
    @PostMapping("/body")
    public String readBody(
            @RequestBody Map<String, Object> data) {

        return "Received Name: " + data.get("name")
                + ", Age: " + data.get("age");
    }

    // 5. Return JSON response
    @GetMapping("/details")
    public Map<String, Object> getDetails() {

        return Map.of(
                "name", "Ravi",
                "age", 22,
                "department", "IT"
        );
    }
}