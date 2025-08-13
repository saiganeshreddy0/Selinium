package com.pandemic.cucumber.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            createInstance("reports/extent-report-" + getCurrentTimeStamp() + ".html");
        }
        return extent;
    }

    private static ExtentReports createInstance(String fileName) {
        ExtentSparkReporter reporter = new ExtentSparkReporter(fileName);

        reporter.config().setTheme(Theme.DARK);
        reporter.config().setDocumentTitle("Pandemic Virus Test Report");
        reporter.config().setReportName("Automation Execution Report");

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Tester", "Kotte Sai Ganesh Reddy");
        return extent;
    }

    private static String getCurrentTimeStamp() {
        return new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    }

    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        String folder = "reports/screenshots/";
        String fileName = screenshotName + "_" + getCurrentTimeStamp() + ".png";
        String dest = folder + fileName;
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destination = new File(dest);
            destination.getParentFile().mkdirs();
            FileUtils.copyFile(src, destination);
            return "screenshots/" + fileName;
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }
}
