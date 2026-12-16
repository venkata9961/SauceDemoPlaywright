package com.automation.saucedemotest.Base;

import com.microsoft.playwright.Page;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.automation.saucedemo.Utils.DriverFactory;

public class BaseTest {

    protected Page page;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.start();
        page = DriverFactory.getPage();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        boolean failed = result.getStatus() == ITestResult.FAILURE;
        DriverFactory.stop(failed ? result.getName() : null);
    }
}
