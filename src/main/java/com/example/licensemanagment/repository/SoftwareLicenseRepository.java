package com.example.licensemanagment.repository;

import com.example.licensemanagment.entity.SoftwareLicense;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface SoftwareLicenseRepository extends JpaRepository<SoftwareLicense, Long> {

    Page<SoftwareLicense> findByDeletedAtIsNull(Pageable pageable);

    Page<SoftwareLicense> findByProductIdAndDeletedAtIsNull(Long productId, Pageable pageable);

    Page<SoftwareLicense> findByExpiresOnBetweenAndDeletedAtIsNull(
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );
}