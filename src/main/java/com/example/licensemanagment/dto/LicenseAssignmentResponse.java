package com.example.licensemanagment.dto;

import java.time.LocalDateTime;

public class LicenseAssignmentResponse {

    private Long id;
    private Long employeeId;
    private String employeeName;
    private String employeeEmail;
    private LocalDateTime assignedAt;
    private LocalDateTime revokedAt;
    private boolean active;

    public LicenseAssignmentResponse() {
    }

    public LicenseAssignmentResponse(Long id, Long employeeId, String employeeName, String employeeEmail,
                                     LocalDateTime assignedAt, LocalDateTime revokedAt, boolean active) {
        this.id = id;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;
        this.assignedAt = assignedAt;
        this.revokedAt = revokedAt;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeeEmail() {
        return employeeEmail;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public LocalDateTime getRevokedAt() {
        return revokedAt;
    }

    public boolean isActive() {
        return active;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setEmployeeEmail(String employeeEmail) {
        this.employeeEmail = employeeEmail;
    }

    public void setAssignedAt(LocalDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }

    public void setRevokedAt(LocalDateTime revokedAt) {
        this.revokedAt = revokedAt;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}