package com.businessmodel.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public class ErrorDto {

    private String errorMessage;
    private int status;
    @JsonFormat(pattern = "dd-MMM-yyyy")
    private LocalDate now;
    private String uri;

    // No-args constructor
    public ErrorDto() {}

    // All-args constructor
    public ErrorDto(String errorMessage, int status, LocalDate now, String uri) {
        this.errorMessage = errorMessage;
        this.status = status;
        this.now = now;
        this.uri = uri;
    }

    // Getters
    public String getErrorMessage() { return errorMessage; }
    public int getStatus() { return status; }
    public LocalDate getNow() { return now; }
    public String getUri() { return uri; }

    // Setters
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    public void setStatus(int status) { this.status = status; }
    public void setNow(LocalDate now) { this.now = now; }
    public void setUri(String uri) { this.uri = uri; }
}
