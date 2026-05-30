package com.example.licensemanagment.service;

import com.example.licensemanagment.dto.ExpiringLicenseReportResponse;
import com.example.licensemanagment.entity.SoftwareLicense;
import com.example.licensemanagment.repository.LicenseAssignmentRepository;
import com.example.licensemanagment.repository.SoftwareLicenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ReportService {

    private final SoftwareLicenseRepository licenseRepository;
    private final LicenseAssignmentRepository assignmentRepository;

    public ReportService(SoftwareLicenseRepository licenseRepository,
                         LicenseAssignmentRepository assignmentRepository) {
        this.licenseRepository = licenseRepository;
        this.assignmentRepository = assignmentRepository;
    }

    public List<ExpiringLicenseReportResponse> getExpiringLicenses() {
        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysFromNow = today.plusDays(30);

        return licenseRepository
                .findByExpiresOnBetweenAndDeletedAtIsNull(today, thirtyDaysFromNow, org.springframework.data.domain.Pageable.unpaged())
                .getContent()
                .stream()
                .map(this::mapToExpiringReport)
                .toList();
    }

    private ExpiringLicenseReportResponse mapToExpiringReport(SoftwareLicense license) {
        long usedSeats = assignmentRepository.countBySoftwareLicenseIdAndRevokedAtIsNull(license.getId());
        long availableSeats = license.getSeats() - usedSeats;
        long daysUntilExpiry = ChronoUnit.DAYS.between(LocalDate.now(), license.getExpiresOn());

        return new ExpiringLicenseReportResponse(
                license.getId(),
                license.getProduct().getName(),
                license.getVendorName(),
                license.getSeats(),
                usedSeats,
                availableSeats,
                license.getExpiresOn(),
                daysUntilExpiry
        );
    }
}