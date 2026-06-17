package com.example.interiordesignplatform.controller;

import com.example.interiordesignplatform.dto.DashboardDTO;
import com.example.interiordesignplatform.service.DashboardService;
import com.example.interiordesignplatform.service.PdfExportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DashboardController {

    private final DashboardService dashboardService;
    private final PdfExportService pdfExportService;

    public DashboardController(
            DashboardService dashboardService,
            PdfExportService pdfExportService) {

        this.dashboardService = dashboardService;
        this.pdfExportService = pdfExportService;
    }

    @GetMapping("/dashboard/stats")
    public DashboardDTO getStats() {

        return dashboardService.getDashboardStats();
    }

    @GetMapping("/dashboard/export/pdf")
    public ResponseEntity<byte[]> exportPdf()
            throws Exception {

        byte[] pdfData =
                pdfExportService
                        .exportDashboardPdf();

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=dashboard-report.pdf"
                )
                .contentType(
                        MediaType.APPLICATION_PDF
                )
                .body(pdfData);
    }
}