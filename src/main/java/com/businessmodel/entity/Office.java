package com.businessmodel.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "offices")
public class Office {

    @Id
    @Column(name = "officeCode")
    private String officeCode;

    @Column(name = "city")
    private String city;

    @Column(name = "phone")
    private String phone;

    @Column(name = "addressLine1")
    private String addressLine1;

    @Column(name = "addressLine2")
    private String addressLine2;

    @Column(name = "state")
    private String state;

    @Column(name = "country")
    private String country;

    @Column(name = "postalCode")
    private String postalCode;

    @Column(name = "territory")
    private String territory;

    @OneToMany(mappedBy = "office", fetch = FetchType.LAZY)
    private List<Employee> employees;

    // No-args constructor
    public Office() {}

    // All-args constructor
    public Office(String officeCode, String city, String phone, String addressLine1, String addressLine2,
                  String state, String country, String postalCode, String territory, List<Employee> employees) {
        this.officeCode = officeCode;
        this.city = city;
        this.phone = phone;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.state = state;
        this.country = country;
        this.postalCode = postalCode;
        this.territory = territory;
        this.employees = employees;
    }

    // Getters
    public String getOfficeCode() { return officeCode; }
    public String getCity() { return city; }
    public String getPhone() { return phone; }
    public String getAddressLine1() { return addressLine1; }
    public String getAddressLine2() { return addressLine2; }
    public String getState() { return state; }
    public String getCountry() { return country; }
    public String getPostalCode() { return postalCode; }
    public String getTerritory() { return territory; }
    public List<Employee> getEmployees() { return employees; }

    // Setters
    public void setOfficeCode(String officeCode) { this.officeCode = officeCode; }
    public void setCity(String city) { this.city = city; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddressLine1(String addressLine1) { this.addressLine1 = addressLine1; }
    public void setAddressLine2(String addressLine2) { this.addressLine2 = addressLine2; }
    public void setState(String state) { this.state = state; }
    public void setCountry(String country) { this.country = country; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public void setTerritory(String territory) { this.territory = territory; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }
}