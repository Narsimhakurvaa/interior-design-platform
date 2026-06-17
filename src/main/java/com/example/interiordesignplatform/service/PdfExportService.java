package com.example.interiordesignplatform.service;

import com.example.interiordesignplatform.dto.DashboardDTO;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class PdfExportService {

    private final DashboardService dashboardService;

    public PdfExportService(
            DashboardService dashboardService) {

        this.dashboardService = dashboardService;
    }

    public byte[] exportDashboardPdf()
            throws Exception {

        DashboardDTO stats =
                dashboardService.getDashboardStats();

        Document document =
                new Document();

        ByteArrayOutputStream out =
                new ByteArrayOutputStream();

        PdfWriter.getInstance(
                document,
                out
        );

        document.open();

        document.add(
                new Paragraph(
                        "Interior Design Platform Report"
                )
        );

        document.add(
                new Paragraph(" ")
        );

        document.add(
                new Paragraph(
                        "Total Users: "
                                + stats.getTotalUsers()
                )
        );

        document.add(
                new Paragraph(
                        "Total Products: "
                                + stats.getTotalProducts()
                )
        );

        document.add(
                new Paragraph(
                        "Total Projects: "
                                + stats.getTotalProjects()
                )
        );

        document.add(
                new Paragraph(
                        "Total Orders: "
                                + stats.getTotalOrders()
                )
        );

        document.add(
                new Paragraph(
                        "Total Revenue: ₹"
                                + stats.getTotalRevenue()
                )
        );

        document.close();

        return out.toByteArray();
    }
}