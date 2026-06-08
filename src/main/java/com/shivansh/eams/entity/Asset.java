package com.shivansh.eams.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

// Ye class Asset table ko represent karegi
@Entity
@Table(name = "assets")
public class Asset {

    @Id // Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto increment ID
    private int assetId;

    @Column(nullable = false) // Asset name mandatory hai
    private String assetName;

    @Column(nullable = false) // Asset type mandatory hai
    private String assetType;

    private LocalDate purchaseDate;

    // Multiple assets ek employee ko assign ho sakte hain
    @ManyToOne
    @JoinColumn(name = "employee_id") // Foreign Key column
    private Employee employee;

    // Default constructor Hibernate ke liye required hai
    public Asset() {
    }

    // Asset object create karne ke liye parameterized constructor
    public Asset(String assetName,
                 String assetType,
                 LocalDate purchaseDate) {
        this.assetName = assetName;
        this.assetType = assetType;
        this.purchaseDate = purchaseDate;
    }

    public int getAssetId() {
        return assetId;
    }

    public void setAssetId(int assetId) {
        this.assetId = assetId;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public String getAssetType() {
        return assetType;
    }

    public void setAssetType(String assetType) {
        this.assetType = assetType;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    // Asset kis employee ko assign hai
    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    @Override
    public String toString() {
        return "Asset{" +
                "assetId=" + assetId +
                ", assetName='" + assetName + '\'' +
                ", assetType='" + assetType + '\'' +
                ", purchaseDate=" + purchaseDate +
                '}';
    }
}