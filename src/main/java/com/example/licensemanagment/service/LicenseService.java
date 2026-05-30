package com.example.licensemanagment.service;

import com.example.licensemanagment.dto.AssignLicenseRequest;
import com.example.licensemanagment.dto.LicenseAssignmentResponse;
import com.example.licensemanagment.dto.LicenseRequest;
import com.example.licensemanagment.dto.LicenseResponse;
import com.example.licensemanagment.dto.LicenseUpdateRequest;
import com.example.licensemanagment.dto.RevokeLicenseRequest;
import com.example.licensemanagment.entity.Employee;
import com.example.licensemanagment.entity.LicenseAssignment;
import com.example.licensemanagment.entity.Product;
import com.example.licensemanagment.entity.SoftwareLicense;
import com.example.licensemanagment.exception.BusinessRuleException;
import com.example.licensemanagment.exception.ResourceNotFoundException;
import com.example.licensemanagment.repository.EmployeeRepository;
import com.example.licensemanagment.repository.LicenseAssignmentRepository;
import com.example.licensemanagment.repository.ProductRepository;
import com.example.licensemanagment.repository.SoftwareLicenseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LicenseService {

    private final SoftwareLicenseRepository licenseRepository;
    private final ProductRepository productRepository;
    private final EmployeeRepository employeeRepository;
    private final LicenseAssignmentRepository assignmentRepository;
    private final AuditLogService auditLogService;

    public LicenseService(SoftwareLicenseRepository licenseRepository,
                          ProductRepository productRepository,
                          EmployeeRepository employeeRepository,
                          LicenseAssignmentRepository assignmentRepository,
                          AuditLogService auditLogService) {
        this.licenseRepository = licenseRepository;
        this.productRepository = productRepository;
        this.employeeRepository = employeeRepository;
        this.assignmentRepository = assignmentRepository;
        this.auditLogService = auditLogService;
    }

    public LicenseResponse createLicense(LicenseRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .filter(p -> p.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (!request.getExpiresOn().isAfter(request.getPurchasedOn())) {
            throw new BusinessRuleException("License expiry date must be after purchase date");
        }

        SoftwareLicense license = new SoftwareLicense(
                product,
                request.getSeats(),
                request.getPurchasedOn(),
                request.getExpiresOn(),
                request.getVendorName()
        );

        SoftwareLicense savedLicense = licenseRepository.save(license);

        auditLogService.log(
                "SoftwareLicense",
                savedLicense.getId(),
                "CREATE_LICENSE",
                "Created license for product: " + savedLicense.getProduct().getName()
        );

        return mapToResponse(savedLicense);
    }

    public Page<LicenseResponse> getAllLicenses(Long productId, Integer expiringWithinDays, Pageable pageable) {
        if (productId != null) {
            return licenseRepository.findByProductIdAndDeletedAtIsNull(productId, pageable)
                    .map(this::mapToResponse);
        }

        if (expiringWithinDays != null) {
            LocalDate today = LocalDate.now();
            LocalDate endDate = today.plusDays(expiringWithinDays);

            return licenseRepository.findByExpiresOnBetweenAndDeletedAtIsNull(today, endDate, pageable)
                    .map(this::mapToResponse);
        }

        return licenseRepository.findByDeletedAtIsNull(pageable)
                .map(this::mapToResponse);
    }

    public LicenseResponse getLicenseById(Long id) {
        SoftwareLicense license = licenseRepository.findById(id)
                .filter(l -> l.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("License not found"));

        return mapToResponse(license);
    }

    public LicenseResponse updateLicense(Long id, LicenseUpdateRequest request) {
        SoftwareLicense license = licenseRepository.findById(id)
                .filter(l -> l.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("License not found"));

        if (!request.getExpiresOn().isAfter(license.getPurchasedOn())) {
            throw new BusinessRuleException("License expiry date must be after purchase date");
        }

        long activeAssignments = assignmentRepository.countBySoftwareLicenseIdAndRevokedAtIsNull(id);

        if (request.getSeats() < activeAssignments) {
            throw new BusinessRuleException("Cannot reduce seats below current active assignment count");
        }

        license.setSeats(request.getSeats());
        license.setExpiresOn(request.getExpiresOn());
        license.setVendorName(request.getVendorName());

        SoftwareLicense updatedLicense = licenseRepository.save(license);

        auditLogService.log(
                "SoftwareLicense",
                updatedLicense.getId(),
                "UPDATE_LICENSE",
                "Updated license metadata"
        );

        return mapToResponse(updatedLicense);
    }

    public void deleteLicense(Long id) {
        SoftwareLicense license = licenseRepository.findById(id)
                .filter(l -> l.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("License not found"));

        license.setDeletedAt(LocalDateTime.now());
        licenseRepository.save(license);

        auditLogService.log(
                "SoftwareLicense",
                license.getId(),
                "DELETE_LICENSE",
                "Soft deleted license for product: " + license.getProduct().getName()
        );
    }

    public LicenseAssignmentResponse assignLicenseSeat(Long licenseId, AssignLicenseRequest request) {
        SoftwareLicense license = licenseRepository.findById(licenseId)
                .filter(l -> l.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("License not found"));

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .filter(e -> e.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        if (license.getExpiresOn().isBefore(LocalDate.now())) {
            throw new BusinessRuleException("Cannot assign employee because the license is expired");
        }

        assignmentRepository.findBySoftwareLicenseIdAndEmployeeIdAndRevokedAtIsNull(licenseId, request.getEmployeeId())
                .ifPresent(existingAssignment -> {
                    throw new BusinessRuleException("Employee already has an active assignment for this license");
                });

        long activeAssignments = assignmentRepository.countBySoftwareLicenseIdAndRevokedAtIsNull(licenseId);

        if (activeAssignments >= license.getSeats()) {
            throw new BusinessRuleException("License seat limit reached. Active assignments cannot exceed total seats.");
        }

        LicenseAssignment assignment = new LicenseAssignment(license, employee);
        LicenseAssignment savedAssignment = assignmentRepository.save(assignment);

        auditLogService.log(
                "LicenseAssignment",
                savedAssignment.getId(),
                "ASSIGN_SEAT",
                "Assigned license " + license.getId() + " to employee " + employee.getFullName()
        );

        return mapAssignmentToResponse(savedAssignment);
    }

    public LicenseAssignmentResponse revokeLicenseSeat(Long licenseId, RevokeLicenseRequest request) {
        LicenseAssignment assignment = assignmentRepository
                .findBySoftwareLicenseIdAndEmployeeIdAndRevokedAtIsNull(licenseId, request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Active assignment not found for this employee and license"));

        assignment.setRevokedAt(LocalDateTime.now());

        LicenseAssignment savedAssignment = assignmentRepository.save(assignment);

        auditLogService.log(
                "LicenseAssignment",
                savedAssignment.getId(),
                "REVOKE_SEAT",
                "Revoked license " + licenseId + " from employee " + savedAssignment.getEmployee().getFullName()
        );

        return mapAssignmentToResponse(savedAssignment);
    }

    private LicenseResponse mapToResponse(SoftwareLicense license) {
        long usedSeats = assignmentRepository.countBySoftwareLicenseIdAndRevokedAtIsNull(license.getId());
        long availableSeats = license.getSeats() - usedSeats;

        List<LicenseAssignmentResponse> assignments = assignmentRepository
                .findBySoftwareLicenseId(license.getId())
                .stream()
                .map(this::mapAssignmentToResponse)
                .toList();

        return new LicenseResponse(
                license.getId(),
                license.getProduct().getId(),
                license.getProduct().getName(),
                license.getSeats(),
                usedSeats,
                availableSeats,
                license.getPurchasedOn(),
                license.getExpiresOn(),
                license.getVendorName(),
                assignments,
                license.getCreatedAt(),
                license.getUpdatedAt()
        );
    }

    private LicenseAssignmentResponse mapAssignmentToResponse(LicenseAssignment assignment) {
        return new LicenseAssignmentResponse(
                assignment.getId(),
                assignment.getEmployee().getId(),
                assignment.getEmployee().getFullName(),
                assignment.getEmployee().getEmail(),
                assignment.getAssignedAt(),
                assignment.getRevokedAt(),
                assignment.isActive()
        );
    }
}