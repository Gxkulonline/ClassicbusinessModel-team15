package com.businessmodel.dto;

public class LoginRequestDto {

    private String username;
    private String password;

    // No-args constructor
    public LoginRequestDto() {}

    // All-args constructor
    public LoginRequestDto(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    // Setters
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
}
