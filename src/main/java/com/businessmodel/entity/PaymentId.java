package com.businessmodel.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PaymentId implements Serializable {

    @Column(name = "customerNumber")
    private Integer customerNumber;

    @Column(name = "checkNumber")
    private String checkNumber;

    // No-args constructor
    public PaymentId() {}

    // All-args constructor
    public PaymentId(Integer customerNumber, String checkNumber) {
        this.customerNumber = customerNumber;
        this.checkNumber = checkNumber;
    }

    // Getters
    public Integer getCustomerNumber() { return customerNumber; }
    public String getCheckNumber() { return checkNumber; }

    // Setters
    public void setCustomerNumber(Integer customerNumber) { this.customerNumber = customerNumber; }
    public void setCheckNumber(String checkNumber) { this.checkNumber = checkNumber; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PaymentId)) return false;
        PaymentId that = (PaymentId) o;
        return Objects.equals(customerNumber, that.customerNumber) &&
               Objects.equals(checkNumber, that.checkNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerNumber, checkNumber);
    }
}