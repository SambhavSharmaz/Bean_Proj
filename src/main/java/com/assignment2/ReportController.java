package com.assignment2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.Scanner;

public class ReportController {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("PDF,Excel:");
        String type = sc.nextLine();
        ApplicationContext a = new AnnotationConfigApplicationContext(configuration.class);
        switch (type.toLowerCase()) {
            case "pdf":
                ReportService pdf = a.getBean(PdfReportService.class);
                pdf.generateReport("PDF");
                break;
            case "excel":
                ReportService excel = a.getBean(ExcelReportService.class);
                excel.generateReport("Excel");
                break;
            default:
                System.out.println("Invalid report type");
        }
    }
}