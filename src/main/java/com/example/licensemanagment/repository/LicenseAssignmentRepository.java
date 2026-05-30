package com.example.licensemanagment.repository;

import com.example.licensemanagment.entity.LicenseAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LicenseAssignmentRepository extends JpaRepository<LicenseAssignment, Long> {

    long countBySoftwareLicenseIdAndRevokedAtIsNull(Long licenseId);

    Optional<LicenseAssignment> findBySoftwareLicenseIdAndEmployeeIdAndRevokedAtIsNull(
            Long licenseId,
            Long employeeId
    );

    List<LicenseAssignment> findBySoftwareLicenseId(Long licenseId);
}