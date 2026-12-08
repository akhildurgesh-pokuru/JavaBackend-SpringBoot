/*
 * Create a POJO class to store login credentials.
 * The username and password received as JSON
 * will be mapped to this Java object.
 */

package com.example.userregistration.model;

public class LoginRequest {

    private String username;
    private String password;

    // Default constructor
    public LoginRequest() {
    }

    // Getter and setter for username
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // Getter and setter for password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}