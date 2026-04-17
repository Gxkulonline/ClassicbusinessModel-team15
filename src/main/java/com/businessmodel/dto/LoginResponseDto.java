package com.businessmodel.dto;

public class LoginResponseDto {

    private String jwt;
    private Long userId;

    // No-args constructor
    public LoginResponseDto() {}

    // All-args constructor
    public LoginResponseDto(String jwt, Long userId) {
        this.jwt = jwt;
        this.userId = userId;
    }

    // Getters
    public String getJwt() { return jwt; }
    public Long getUserId() { return userId; }

    // Setters
    public void setJwt(String jwt) { this.jwt = jwt; }
    public void setUserId(Long userId) { this.userId = userId; }
}
