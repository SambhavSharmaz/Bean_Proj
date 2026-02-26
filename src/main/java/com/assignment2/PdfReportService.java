package com.assignment2;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PdfReportService implements ReportService {
    @Override
    public void generateReport(String reportType) {
        System.out.println("Generating PDF report of type: " + reportType);
    }
}
