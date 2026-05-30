package com.example.licensemanagment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProductRequest {

    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 100, message = "Product name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Vendor name is required")
    @Size(min = 2, max = 100, message = "Vendor name must be between 2 and 100 characters")
    private String vendorName;

    @Size(max = 500, message = "Description cannot be longer than 500 characters")
    private String description;

    public ProductRequest() {
    }

    public String getName() {
        return name;
    }

    public String getVendorName() {
        return vendorName;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}