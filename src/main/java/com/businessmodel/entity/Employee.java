package com.businessmodel.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @Column(name = "employeeNumber")
    private Integer employeeNumber;

    @Column(name = "lastName")
    private String lastName;

    @Column(name = "firstName")
    private String firstName;

    @Column(name = "extension")
    private String extension;

    @Column(name = "email")
    private String email;

    @OneToMany(mappedBy = "salesRep", fetch = FetchType.LAZY)
    private List<Customer> customers;

    @ManyToOne
    @JoinColumn(name = "officeCode", referencedColumnName = "officeCode")
    private Office office;

    @ManyToOne
    @JoinColumn(name = "reportsTo", referencedColumnName = "employeeNumber")
    private Employee manager;

    @Column(name = "jobTitle")
    private String jobTitle;

    // No-args constructor
    public Employee() {}

    // All-args constructor
    public Employee(Integer employeeNumber, String lastName, String firstName, String extension,
                    String email, List<Customer> customers, Office office, Employee manager, String jobTitle) {
        this.employeeNumber = employeeNumber;
        this.lastName = lastName;
        this.firstName = firstName;
        this.extension = extension;
        this.email = email;
        this.customers = customers;
        this.office = office;
        this.manager = manager;
        this.jobTitle = jobTitle;
    }

    // Getters
    public Integer getEmployeeNumber() { return employeeNumber; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getExtension() { return extension; }
    public String getEmail() { return email; }
    public List<Customer> getCustomers() { return customers; }
    public Office getOffice() { return office; }
    public Employee getManager() { return manager; }
    public String getJobTitle() { return jobTitle; }

    // Setters
    public void setEmployeeNumber(Integer employeeNumber) { this.employeeNumber = employeeNumber; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setExtension(String extension) { this.extension = extension; }
    public void setEmail(String email) { this.email = email; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }
    public void setOffice(Office office) { this.office = office; }
    public void setManager(Employee manager) { this.manager = manager; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
}
