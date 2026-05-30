package com.example.licensemanagment.controller;

import com.example.licensemanagment.dto.AssignLicenseRequest;
import com.example.licensemanagment.dto.LicenseAssignmentResponse;
import com.example.licensemanagment.dto.LicenseRequest;
import com.example.licensemanagment.dto.LicenseResponse;
import com.example.licensemanagment.dto.LicenseUpdateRequest;
import com.example.licensemanagment.dto.RevokeLicenseRequest;
import com.example.licensemanagment.service.LicenseService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/licenses")
public class LicenseController {

    private final LicenseService licenseService;

    public LicenseController(LicenseService licenseService) {
        this.licenseService = licenseService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LicenseResponse createLicense(@Valid @RequestBody LicenseRequest request) {
        return licenseService.createLicense(request);
    }

    @GetMapping
    public Page<LicenseResponse> getAllLicenses(
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false) Integer expiringWithinDays,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return licenseService.getAllLicenses(productId, expiringWithinDays, PageRequest.of(page, size));
    }

    @GetMapping("/{id}")
    public LicenseResponse getLicenseById(@PathVariable Long id) {
        return licenseService.getLicenseById(id);
    }

    @PutMapping("/{id}")
    public LicenseResponse updateLicense(
            @PathVariable Long id,
            @Valid @RequestBody LicenseUpdateRequest request
    ) {
        return licenseService.updateLicense(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteLicense(@PathVariable Long id) {
        licenseService.deleteLicense(id);
    }

    @PostMapping("/{id}/assign")
    public LicenseAssignmentResponse assignLicenseSeat(
            @PathVariable Long id,
            @Valid @RequestBody AssignLicenseRequest request
    ) {
        return licenseService.assignLicenseSeat(id, request);
    }

    @PostMapping("/{id}/revoke")
    public LicenseAssignmentResponse revokeLicenseSeat(
            @PathVariable Long id,
            @Valid @RequestBody RevokeLicenseRequest request
    ) {
        return licenseService.revokeLicenseSeat(id, request);
    }
}