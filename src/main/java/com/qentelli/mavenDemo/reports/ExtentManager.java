package com.qentelli.mavenDemo.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                    System.getProperty("user.dir")
                    + "/reports/ExtentReport.html");

            reporter.config().setReportName(
                    "Automation Report");

            reporter.config().setDocumentTitle(
                    "Selenium Test Results");

            extent = new ExtentReports();

            extent.attachReporter(reporter);
        }

        return extent;
    }
}