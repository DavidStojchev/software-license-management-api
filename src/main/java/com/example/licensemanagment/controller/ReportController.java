package com.example.licensemanagment.controller;

import com.example.licensemanagment.dto.ExpiringLicenseReportResponse;
import com.example.licensemanagment.service.ReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/expiring-licenses")
    public List<ExpiringLicenseReportResponse> getExpiringLicenses() {
        return reportService.getExpiringLicenses();
    }
}