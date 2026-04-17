package com.businessmodel.dto;

public class SignupResponseDto {

    private Long id;
    private String username;

    // No-args constructor
    public SignupResponseDto() {}

    // All-args constructor
    public SignupResponseDto(Long id, String username) {
        this.id = id;
        this.username = username;
    }

    // Getters
    public Long getId() { return id; }
    public String getUsername() { return username; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
}
