package com.businessmodel.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @Column(name = "customerNumber")
    private Integer customerNumber;

    @Column(name = "customerName")
    private String customerName;

    @Column(name = "contactLastName")
    private String contactLastName;

    @Column(name = "contactFirstName")
    private String contactFirstName;

    @Column(name = "phone")
    private String phone;

    @Column(name = "addressLine1")
    private String addressLine1;

    @Column(name = "addressLine2")
    private String addressLine2;

    @Column(name = "city")
    private String city;

    @Column(name = "state")
    private String state;

    @Column(name = "postalCode")
    private String postalCode;

    @Column(name = "country")
    private String country;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private List<Order> orders;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private List<Payment> payments;

    @ManyToOne
    @JoinColumn(name = "salesRepEmployeeNumber", referencedColumnName = "employeeNumber")
    private Employee salesRep;

    @Column(name = "creditLimit")
    private BigDecimal creditLimit;

    // No-args constructor
    public Customer() {}

    // All-args constructor
    public Customer(Integer customerNumber, String customerName, String contactLastName,
                    String contactFirstName, String phone, String addressLine1, String addressLine2,
                    String city, String state, String postalCode, String country,
                    List<Order> orders, List<Payment> payments, Employee salesRep, BigDecimal creditLimit) {
        this.customerNumber = customerNumber;
        this.customerName = customerName;
        this.contactLastName = contactLastName;
        this.contactFirstName = contactFirstName;
        this.phone = phone;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.city = city;
        this.state = state;
        this.postalCode = postalCode;
        this.country = country;
        this.orders = orders;
        this.payments = payments;
        this.salesRep = salesRep;
        this.creditLimit = creditLimit;
    }

    // Getters
    public Integer getCustomerNumber() { return customerNumber; }
    public String getCustomerName() { return customerName; }
    public String getContactLastName() { return contactLastName; }
    public String getContactFirstName() { return contactFirstName; }
    public String getPhone() { return phone; }
    public String getAddressLine1() { return addressLine1; }
    public String getAddressLine2() { return addressLine2; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getPostalCode() { return postalCode; }
    public String getCountry() { return country; }
    public List<Order> getOrders() { return orders; }
    public List<Payment> getPayments() { return payments; }
    public Employee getSalesRep() { return salesRep; }
    public BigDecimal getCreditLimit() { return creditLimit; }

    // Setters
    public void setCustomerNumber(Integer customerNumber) { this.customerNumber = customerNumber; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setContactLastName(String contactLastName) { this.contactLastName = contactLastName; }
    public void setContactFirstName(String contactFirstName) { this.contactFirstName = contactFirstName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddressLine1(String addressLine1) { this.addressLine1 = addressLine1; }
    public void setAddressLine2(String addressLine2) { this.addressLine2 = addressLine2; }
    public void setCity(String city) { this.city = city; }
    public void setState(String state) { this.state = state; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public void setCountry(String country) { this.country = country; }
    public void setOrders(List<Order> orders) { this.orders = orders; }
    public void setPayments(List<Payment> payments) { this.payments = payments; }
    public void setSalesRep(Employee salesRep) { this.salesRep = salesRep; }
    public void setCreditLimit(BigDecimal creditLimit) { this.creditLimit = creditLimit; }
}
