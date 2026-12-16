package com.automation.saucedemotest.Listeners;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentManager {

    private static ExtentReports extent;

    private ExtentManager() { }

    public static synchronized ExtentReports get() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-report/index.html");
            spark.config().setReportName("SauceDemo Playwright Tests");
            spark.config().setDocumentTitle("Playwright Java Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tool", "Playwright for Java");
            extent.setSystemInfo("Application", "https://www.saucedemo.com");
        }
        return extent;
    }
}
