package com.businessmodel.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AmountDto {

    @NotNull
    private Integer customerNumber;
    @NotBlank
    private String checkNumber;
    @NotNull
    private LocalDate paymentDate;
    @NotNull
    private BigDecimal amount;

    private BigDecimal totalAmount;

    private Integer year;

    // No-args constructor
    public AmountDto() {}

    // All-args constructor
    public AmountDto(Integer customerNumber, String checkNumber, LocalDate paymentDate,
                     BigDecimal amount, BigDecimal totalAmount, Integer year) {
        this.customerNumber = customerNumber;
        this.checkNumber = checkNumber;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.totalAmount = totalAmount;
        this.year = year;
    }

    public AmountDto(final Integer year, final BigDecimal totalAmount) {
        this.year = year;
        this.totalAmount = totalAmount;
    }

    public AmountDto(Integer customerNumber, String checkNumber, BigDecimal amount, String paymentDate) {
        this.customerNumber = customerNumber;
        this.checkNumber = checkNumber;
        this.amount = amount;
        this.paymentDate = LocalDate.parse(paymentDate);
    }

    // Getters
    public Integer getCustomerNumber() { return customerNumber; }
    public String getCheckNumber() { return checkNumber; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public BigDecimal getAmount() { return amount; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public Integer getYear() { return year; }

    // Setters
    public void setCustomerNumber(Integer customerNumber) { this.customerNumber = customerNumber; }
    public void setCheckNumber(String checkNumber) { this.checkNumber = checkNumber; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public void setYear(Integer year) { this.year = year; }
}
