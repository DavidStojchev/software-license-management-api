package com.example.licensemanagment.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class LicenseResponse {

    private Long id;
    private Long productId;
    private String productName;
    private Integer seats;
    private Long usedSeats;
    private Long availableSeats;
    private LocalDate purchasedOn;
    private LocalDate expiresOn;
    private String vendorName;
    private List<LicenseAssignmentResponse> assignments;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public LicenseResponse() {
    }

    public LicenseResponse(Long id, Long productId, String productName, Integer seats,
                           Long usedSeats, Long availableSeats,
                           LocalDate purchasedOn, LocalDate expiresOn, String vendorName,
                           List<LicenseAssignmentResponse> assignments,
                           LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.seats = seats;
        this.usedSeats = usedSeats;
        this.availableSeats = availableSeats;
        this.purchasedOn = purchasedOn;
        this.expiresOn = expiresOn;
        this.vendorName = vendorName;
        this.assignments = assignments;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public Integer getSeats() {
        return seats;
    }

    public Long getUsedSeats() {
        return usedSeats;
    }

    public Long getAvailableSeats() {
        return availableSeats;
    }

    public LocalDate getPurchasedOn() {
        return purchasedOn;
    }

    public LocalDate getExpiresOn() {
        return expiresOn;
    }

    public String getVendorName() {
        return vendorName;
    }

    public List<LicenseAssignmentResponse> getAssignments() {
        return assignments;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setSeats(Integer seats) {
        this.seats = seats;
    }

    public void setUsedSeats(Long usedSeats) {
        this.usedSeats = usedSeats;
    }

    public void setAvailableSeats(Long availableSeats) {
        this.availableSeats = availableSeats;
    }

    public void setPurchasedOn(LocalDate purchasedOn) {
        this.purchasedOn = purchasedOn;
    }

    public void setExpiresOn(LocalDate expiresOn) {
        this.expiresOn = expiresOn;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public void setAssignments(List<LicenseAssignmentResponse> assignments) {
        this.assignments = assignments;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}