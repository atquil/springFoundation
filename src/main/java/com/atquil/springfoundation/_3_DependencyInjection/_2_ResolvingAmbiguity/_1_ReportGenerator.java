package com.atquil.springfoundation._3_DependencyInjection._2_ResolvingAmbiguity;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/**
 * @author atquil
 */

// Interface for report generation strategy
interface ReportGenerator {
    void generateReport(String reportFileName);
}
// Default bean marked as @Primary; injected when no qualifier is specified
@Slf4j
@Component("pdf")
@Primary
class PdfReportGenerator implements ReportGenerator {
    @Override
    public void generateReport(String title) {
        log.info("[PdfReportGenerator] Generating PDF report: {}", title);
    }
}
// Alternative bean with explicit name; must be injected using @Qualifier
@Slf4j
@Component("excel")
class ExcelReportGenerator implements ReportGenerator {
    @Override
    public void generateReport(String title) {
        log.info("[ExcelReportGenerator] Generating Excel report: {}", title);
    }
}

// Consumer demonstrating injection precedence: @Qualifier > @Primary > default
@Slf4j
@Component
@RequiredArgsConstructor
public class _1_ReportGenerator {

    @Qualifier("excel") // Injects ExcelReportGenerator explicitly
    private final ReportGenerator reportGenerator;

    private final ReportGenerator reportGeneratorUsingPrimary; // Injects PdfReportGenerator via @Primary

    @PostConstruct
    public void init() {
        log.info("------------- Bean Selection Precedence Started -------------");

        reportGenerator.generateReport("Monthly Sales Report");
        log.info("✅ [ReportGenerator] Using @Qualifier('excel') → {}", reportGenerator.getClass().getSimpleName());

        reportGeneratorUsingPrimary.generateReport("Annual Summary Report");
        log.info("✅ [ReportGenerator] Using @Primary → {}", reportGeneratorUsingPrimary.getClass().getSimpleName());

        log.info("------------- Bean Selection Precedence Ended ---------------");
    }
}