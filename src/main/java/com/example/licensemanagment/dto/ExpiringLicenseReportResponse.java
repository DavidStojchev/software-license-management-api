package com.example.licensemanagment.dto;

import java.time.LocalDate;

public class ExpiringLicenseReportResponse {

    private Long licenseId;
    private String productName;
    private String vendorName;
    private Integer seats;
    private Long usedSeats;
    private Long availableSeats;
    private LocalDate expiresOn;
    private Long daysUntilExpiry;

    public ExpiringLicenseReportResponse() {
    }

    public ExpiringLicenseReportResponse(Long licenseId, String productName, String vendorName,
                                         Integer seats, Long usedSeats, Long availableSeats,
                                         LocalDate expiresOn, Long daysUntilExpiry) {
        this.licenseId = licenseId;
        this.productName = productName;
        this.vendorName = vendorName;
        this.seats = seats;
        this.usedSeats = usedSeats;
        this.availableSeats = availableSeats;
        this.expiresOn = expiresOn;
        this.daysUntilExpiry = daysUntilExpiry;
    }

    public Long getLicenseId() {
        return licenseId;
    }

    public String getProductName() {
        return productName;
    }

    public String getVendorName() {
        return vendorName;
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

    public LocalDate getExpiresOn() {
        return expiresOn;
    }

    public Long getDaysUntilExpiry() {
        return daysUntilExpiry;
    }

    public void setLicenseId(Long licenseId) {
        this.licenseId = licenseId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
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

    public void setExpiresOn(LocalDate expiresOn) {
        this.expiresOn = expiresOn;
    }

    public void setDaysUntilExpiry(Long daysUntilExpiry) {
        this.daysUntilExpiry = daysUntilExpiry;
    }
}