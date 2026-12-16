package com.automation.saucedemotest.Listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.automation.saucedemo.Utils.DriverFactory;
import com.automation.saucedemo.Utils.ScreenshotUtil;
import com.microsoft.playwright.Page;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Base64;

public class TestListener implements ITestListener {

    private static final ExtentReports EXTENT = ExtentManager.get();
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        TEST.set(EXTENT.createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        TEST.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Page page = DriverFactory.getPage();

        if (page != null) {
            try {
                byte[] shot = ScreenshotUtil.capture(page, result.getName());
                String base64 = Base64.getEncoder().encodeToString(shot);

                TEST.get().fail(
                    result.getThrowable(),
                    MediaEntityBuilder.createScreenCaptureFromBase64String(
                        base64, "Failure screenshot"
                    ).build()
                );
                return;

            } catch (Exception ignored) {
                // Record failure without screenshot
            }
        }

        TEST.get().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        EXTENT.flush();
    }
}
