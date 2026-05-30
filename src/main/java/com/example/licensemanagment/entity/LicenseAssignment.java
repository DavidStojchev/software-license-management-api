package com.example.licensemanagment.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "license_assignments")
public class LicenseAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many assignments can belong to one license
    @ManyToOne
    @JoinColumn(name = "license_id", nullable = false)
    private SoftwareLicense softwareLicense;

    // Many assignments can belong to one employee
    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private LocalDateTime assignedAt;
    private LocalDateTime revokedAt;

    @PrePersist
    public void onCreate() {
        this.assignedAt = LocalDateTime.now();
    }

    public LicenseAssignment() {
    }

    public LicenseAssignment(SoftwareLicense softwareLicense, Employee employee) {
        this.softwareLicense = softwareLicense;
        this.employee = employee;
    }

    public Long getId() {
        return id;
    }

    public SoftwareLicense getSoftwareLicense() {
        return softwareLicense;
    }

    public Employee getEmployee() {
        return employee;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public LocalDateTime getRevokedAt() {
        return revokedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSoftwareLicense(SoftwareLicense softwareLicense) {
        this.softwareLicense = softwareLicense;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public void setAssignedAt(LocalDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }

    public void setRevokedAt(LocalDateTime revokedAt) {
        this.revokedAt = revokedAt;
    }

    public boolean isActive() {
        return revokedAt == null;
    }
}