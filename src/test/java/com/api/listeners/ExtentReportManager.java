package com.api.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter("test-output/ExtentReport.html");

            sparkReporter.config().setDocumentTitle("API Automation Test Report");
            sparkReporter.config().setReportName("REST Assured API Test Results");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Project", "REST Assured API Automation Framework");
            extent.setSystemInfo("Automation Tool", "REST Assured");
            extent.setSystemInfo("Language", "Java");
            extent.setSystemInfo("Test Framework", "TestNG");
        }

        return extent;
    }
}