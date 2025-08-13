package com.pandemic.hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.pandemic.cucumber.setup.DriverSetup;
import com.pandemic.cucumber.utils.ExtentReportManager;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    public static ExtentReports extent;
    public static ExtentTest test;

    @Before
    public void setup(Scenario scenario) {
        DriverSetup.getDriver();
        extent = ExtentReportManager.getInstance();
        test = extent.createTest(scenario.getName());
        System.out.println("Starting Scenario: " + scenario.getName());
        String screenshotPath = ExtentReportManager.takeScreenshot(DriverSetup.getDriver(), "start_" + cleanName(scenario.getName()));
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            String screenshotPath = ExtentReportManager.takeScreenshot(DriverSetup.getDriver(), "fail_" + cleanName(scenario.getName()));
            if (screenshotPath != null) {
                test.fail("Scenario failed").addScreenCaptureFromPath(screenshotPath);
            } else {
                test.fail("Scenario failed (screenshot unavailable)");
            }
        } else {
            test.pass("Scenario passed");
        }
        String screenshotPath = ExtentReportManager.takeScreenshot(DriverSetup.getDriver(), "end_" + cleanName(scenario.getName()));
        extent.flush();
        
        System.out.println("Closing browser after scenario: " + scenario.getName());
        DriverSetup.closeDriver();
    }

    private String cleanName(String name) {
        return name.replaceAll("[^a-zA-Z0-9_-]", "_");
    }
}
