package com.example.licensemanagment.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class LicenseUpdateRequest {

    @NotNull(message = "Seats are required")
    @Min(value = 1, message = "Seats must be at least 1")
    private Integer seats;

    @NotNull(message = "Expiry date is required")
    private LocalDate expiresOn;

    @NotBlank(message = "Vendor name is required")
    @Size(min = 2, max = 100, message = "Vendor name must be between 2 and 100 characters")
    private String vendorName;

    public LicenseUpdateRequest() {
    }

    public Integer getSeats() {
        return seats;
    }

    public LocalDate getExpiresOn() {
        return expiresOn;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setSeats(Integer seats) {
        this.seats = seats;
    }

    public void setExpiresOn(LocalDate expiresOn) {
        this.expiresOn = expiresOn;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }
}