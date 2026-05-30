package com.example.licensemanagment.dto;

import jakarta.validation.constraints.NotNull;

public class AssignLicenseRequest {

    @NotNull(message = "Employee ID is required")
    private Long employeeId;

    public AssignLicenseRequest() {
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
}