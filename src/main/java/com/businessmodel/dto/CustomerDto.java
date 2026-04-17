package com.businessmodel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
public class CustomerDto {
    @NotNull
    private Integer customerNumber;
    @NotNull
    @NotBlank
    private String customerName;
    private String contactLastName;
    private String contactFirstName;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String postalCode;
    @NotNull
    private String country;
    @NotNull
    private String phone;
    private BigDecimal creditLimit;
    public CustomerDto() {}
    public CustomerDto(Integer customerNumber, String customerName, String contactLastName,
                       String contactFirstName, String addressLine1, String addressLine2,
                       String city, String state, String postalCode, String country,
                       String phone, BigDecimal creditLimit) {
        this.customerNumber = customerNumber;
        this.customerName = customerName;
        this.contactLastName = contactLastName;
        this.contactFirstName = contactFirstName;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.city = city;
        this.state = state;
        this.postalCode = postalCode;
        this.country = country;
        this.phone = phone;
        this.creditLimit = creditLimit;
    }
    // Getters
    public Integer getCustomerNumber() { return customerNumber; }
    public String getCustomerName() { return customerName; }
    public String getContactLastName() { return contactLastName; }
    public String getContactFirstName() { return contactFirstName; }
    public String getAddressLine1() { return addressLine1; }
    public String getAddressLine2() { return addressLine2; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getPostalCode() { return postalCode; }
    public String getCountry() { return country; }
    public String getPhone() { return phone; }
    public BigDecimal getCreditLimit() { return creditLimit; }
    // Setters
    public void setCustomerNumber(Integer customerNumber) { this.customerNumber = customerNumber; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setContactLastName(String contactLastName) { this.contactLastName = contactLastName; }
    public void setContactFirstName(String contactFirstName) { this.contactFirstName = contactFirstName; }
    public void setAddressLine1(String addressLine1) { this.addressLine1 = addressLine1; }
    public void setAddressLine2(String addressLine2) { this.addressLine2 = addressLine2; }
    public void setCity(String city) { this.city = city; }
    public void setState(String state) { this.state = state; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public void setCountry(String country) { this.country = country; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setCreditLimit(BigDecimal creditLimit) { this.creditLimit = creditLimit; }
}
