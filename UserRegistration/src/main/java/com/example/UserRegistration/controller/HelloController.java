/*
 * Create a simple REST controller using Spring Boot.
 * Accept a GET request and return a welcome message
 * to the client through the browser.
 */

package com.example.userregistration.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Handle requests to the root URL
    @GetMapping("/")
    public String home() {
        return "Welcome to Spring Boot";
    }

    // Handle requests to /hello
    @GetMapping("/hello")
    public String sayHello() {
        return "This is my first Spring Boot application";
    }
}