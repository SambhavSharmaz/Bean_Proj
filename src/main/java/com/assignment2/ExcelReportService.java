package com.assignment2;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class ExcelReportService implements ReportService{
    public void generateReport(String reportType) {
        System.out.println("Generating Excel report of type: " + reportType);
    }
}