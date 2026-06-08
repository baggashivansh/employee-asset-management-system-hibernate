package com.shivansh.eams.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Ye class Employee table ko represent karegi
@Entity
@Table(name = "employees")
public class Employee {

    @Id // Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto increment ID
    private int employeeId;

    @Column(nullable = false) // Employee name mandatory hai
    private String employeeName;

    @Column(unique = true, nullable = false) // Duplicate email allow nahi
    private String email;

    @Column(nullable = false) // Department mandatory hai
    private String department;

    private LocalDate joiningDate;

    // Ek employee ke paas multiple assets ho sakte hain
    @OneToMany(
            mappedBy = "employee", // Mapping Asset class ke employee field se hogi
            cascade = CascadeType.ALL, // Employee par operation assets par bhi apply hoga
            orphanRemoval = true, // Relation remove hua to asset bhi delete hoga
            fetch = FetchType.EAGER // Employee ke saath assets bhi load kar lo
    )
    private List<Asset> assets = new ArrayList<>();

    // Default constructor Hibernate ke liye required hai
    public Employee() {
    }

    // Employee object create karne ke liye parameterized constructor
    public Employee(String employeeName,
                    String email,
                    String department,
                    LocalDate joiningDate) {
        this.employeeName = employeeName;
        this.email = email;
        this.department = department;
        this.joiningDate = joiningDate;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    // Employee ke assigned assets return karega
    public List<Asset> getAssets() {
        return assets;
    }

    public void setAssets(List<Asset> assets) {
        this.assets = assets;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", joiningDate=" + joiningDate +
                '}';
    }
}