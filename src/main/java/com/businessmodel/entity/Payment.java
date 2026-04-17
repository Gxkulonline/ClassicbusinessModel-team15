package com.businessmodel.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payments")
public class Payment {

    @EmbeddedId
    private PaymentId paymentId;

    @ManyToOne
    @MapsId("customerNumber")
    @JoinColumn(name = "customerNumber", referencedColumnName = "customerNumber")
    private Customer customer;

    @Column(name = "paymentDate", nullable = false)
    private LocalDate paymentDate;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    // No-args constructor
    public Payment() {}

    // All-args constructor
    public Payment(PaymentId paymentId, Customer customer, LocalDate paymentDate, BigDecimal amount) {
        this.paymentId = paymentId;
        this.customer = customer;
        this.paymentDate = paymentDate;
        this.amount = amount;
    }

    // Getters
    public PaymentId getPaymentId() { return paymentId; }
    public Customer getCustomer() { return customer; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public BigDecimal getAmount() { return amount; }

    // Setters
    public void setPaymentId(PaymentId paymentId) { this.paymentId = paymentId; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}