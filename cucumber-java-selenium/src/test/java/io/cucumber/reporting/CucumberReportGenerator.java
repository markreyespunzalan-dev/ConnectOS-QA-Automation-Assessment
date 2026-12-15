
package io.cucumber.reporting;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.IOException;
import java.util.Collections;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class CucumberReportGenerator {

    public static Path generateReport() {

        LocalDateTime now = LocalDateTime.now();

        String dateFolder = now.format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd")
        );

        String runFolder = now.format(
                DateTimeFormatter.ofPattern("HH-mm-ss")
        );

        Path reportPath = Paths.get(
                "target", "test-reports", dateFolder, runFolder
        );

        try {
            Files.createDirectories(reportPath);
            System.out.println("Report folder created: " + reportPath);
            return reportPath;

        } catch (IOException e) {
            throw new RuntimeException("Unable to create report folder", e);
        }
    }

    public static Path copyJsonReport(Path reportPath) {

        Path source = Paths.get(
                "target", "cucumber-report", "cucumber.json"
        );

        Path destination = reportPath.resolve("cucumber.json");

        try {
            return Files.copy(source, destination);

        } catch (IOException e) {
            throw new RuntimeException("Unable to copy JSON report", e);
        }
    }

    public static void createHtmlReport(Path reportPath, Path jsonFile) {

        Configuration configuration = new Configuration(
                reportPath.toFile(),
                "ConnectOS Automation Assessment"
        );

        ReportBuilder reportBuilder = new ReportBuilder(
                Collections.singletonList(jsonFile.toAbsolutePath().toString()),
                configuration
        );

        reportBuilder.generateReports();
    }

    public static void main(String[] args) {

        Path reportPath = generateReport();

        Path jsonFile = copyJsonReport(reportPath);

        createHtmlReport(reportPath, jsonFile);

        System.out.println("HTML report generated: " + reportPath);
    }
}
