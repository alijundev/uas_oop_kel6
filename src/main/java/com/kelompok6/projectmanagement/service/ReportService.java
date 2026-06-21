package com.kelompok6.projectmanagement.service;

import java.io.File;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

import com.kelompok6.projectmanagement.config.DatabaseConfig;
import com.kelompok6.projectmanagement.model.Project;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

public class ReportService {

    public static String generateProjectReport(Project project) {
        try {
            // Load the jrxml template
            InputStream jrxmlStream = ReportService.class
                .getClassLoader()
                .getResourceAsStream("reports/laporan_project.jrxml");

            if (jrxmlStream == null) {
                System.out.println("Template laporan_project.jrxml tidak ditemukan!");
                return null;
            }

            // Compile the JRXML
            JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlStream);

            // Set parameters
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("projectId", project.getId());
            parameters.put("projectName", project.getName());
            parameters.put("projectDesc", project.getDescription());

            // Fill the report with DB connection
            try (Connection conn = DatabaseConfig.getConnection()) {
                JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);

                // Create reports directory if it doesn't exist
                File reportsDir = new File("reports");
                if (!reportsDir.exists()) {
                    reportsDir.mkdirs();
                }

                // Export to PDF
                String outputPath = "reports/laporan_project_" + project.getId() + ".pdf";
                JasperExportManager.exportReportToPdfFile(jasperPrint, outputPath);
                return outputPath;
            }
        } catch (Exception e) {
            System.out.println("Gagal menghasilkan laporan PDF!");
            e.printStackTrace();
            return null;
        }
    }
}
