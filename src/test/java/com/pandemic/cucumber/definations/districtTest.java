package com.pandemic.cucumber.definations;

import java.util.HashMap;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.pandemic.cucumber.pagebeam.districtPageFactory;
import com.pandemic.cucumber.setup.ConfigFileReader;
import com.pandemic.cucumber.setup.DriverSetup;
import com.pandemic.cucumber.utils.ExcelReader;
import com.pandemic.cucumber.utils.ExtentReportManager;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class districtTest {
	
    public static WebDriver getDriver() {
        return DriverSetup.getDriver();
    }
    
    public static districtPageFactory getDistrictPageFactory() {
        return new districtPageFactory(getDriver());
    }
    
    public static ConfigFileReader file;
    public static final Logger logger = LogManager.getLogger(virusTest.class);
    List<HashMap<String, String>> datamap;
    
    public static ExtentReports extent = ExtentReportManager.getInstance();
    public static ExtentTest test;
    
    
    @Given("I am on the District Pass page")
    public void go_to_page() {
        file = new ConfigFileReader();
        WebDriver driver = getDriver();
        driver.get(file.getDistrictUrl());
        
        logger.info("Initiating Driver and navigating to district Pass page");
        test = extent.createTest("District Test Scenario: " + driver.getTitle());
        test.info("Navigated to district pass page");
    }
    
    
    @When("I Fill in the following details from Excel sheet {int}")
    public void fillDistrictPass(int row) {
        SoftAssert softAssert = new SoftAssert();
        WebDriver driver = getDriver();
        districtPageFactory Districtpf = getDistrictPageFactory();
        
        datamap = ExcelReader.data(System.getProperty("user.dir")+"/src/test/resources/testData/TestData.xlsx", "Sheet1");
        
        logger.info("Total rows in Excel: " + datamap.size());
        logger.info("Processing row number: " + row);
        
        int index= row-1;
        
        if (index >= datamap.size()) {
            logger.error("Row index " + index + " is out of bounds. Excel has " + datamap.size() + " rows.");
            test.fail("Row index " + index + " is out of bounds. Excel has " + datamap.size() + " rows.");
            return;
        }
        
        String name = datamap.get(index).get("Name");    
        String email = datamap.get(index).get("Email");
        String mobile = datamap.get(index).get("Mobile");
        String district = datamap.get(index).get("District");
        String gender = datamap.get(index).get("Gender");
        String aadhaarNo = datamap.get(index).get("Aadhaar Number");
        String reason = datamap.get(index).get("Reason");
        
        // logger for the data being used
        logger.info("Using data from Excel row " + row + ":");
        logger.info("Name: " + name);
        logger.info("Email: " + email);
        logger.info("Mobile: " + mobile);
        logger.info("District: " + district);
        logger.info("Gender: " + gender);
        logger.info("Aadhaar: " + aadhaarNo);
        logger.info("Reason: " + reason);
        
        String part1 = mobile.substring(0, 3);  
        String part2 = mobile.substring(3, 6);   
        String part3 = mobile.substring(6, 10);
        
        
        Districtpf.setName(name);
        try {
            softAssert.assertTrue(Districtpf.getDistrictElement().isDisplayed(), "District dropdown not visible");
            logger.info("Assertion checked: District dropdown is visible");
            test.pass("District dropdown is visible");
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "district_dropdown_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed: District dropdown not visible", e);
            test.fail("District dropdown not visible");
        }
        
        
        try {
            softAssert.assertTrue(name != null && !name.isEmpty(), "Name is empty");
            logger.info("Assertion checked: Name is not empty");
            test.pass("Name is not empty");
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "name_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed: Name is empty", e);
            test.fail("Name is empty");
        }
        
        
        Districtpf.setEmail(email);
        try {
            softAssert.assertTrue(email != null && !email.isEmpty(), "Email is empty");
            logger.info("Assertion checked: Email is not empty");
            test.pass("Email is not empty");
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "email_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed: Email is empty", e);
            test.fail("Email is empty");
        }
        
        
        Districtpf.setMobile(part1, part2, part3);
        try {
            softAssert.assertTrue(part1.length() == 3 && part2.length() == 3 && part3.length() == 4, "Mobile number is not of expected length");
            logger.info("Assertion checked: Mobile number is of expected length");
            test.pass("Mobile is of expected length");
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "mobile_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed: Mobile number is not of expected length", e);
            test.fail("Mobile number is not of expected length");
        }
        
        
        WebElement districtDropdown = Districtpf.getDistrictElement();
        Select districtDropdownElement = new Select(districtDropdown);
        districtDropdownElement.selectByVisibleText(district);
        try {
            String selectedDistrict = districtDropdownElement.getFirstSelectedOption().getText().trim();
            softAssert.assertEquals(selectedDistrict, district, "District dropdown selection did not match");
            logger.info("Assertion checked: District dropdown selected: " + selectedDistrict);
            test.pass("District dropdown selected: " + selectedDistrict);
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "district_selection_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed: District dropdown selection did not match", e);
            test.fail("District dropdown selection did not match");
        }
        
        
        
        Districtpf.setGender(gender);
        try {
            boolean isSelected = (gender.equalsIgnoreCase("Male") && Districtpf.genderMale.isSelected()) ||
                                 (gender.equalsIgnoreCase("Female") && Districtpf.genderFemale.isSelected()) ||
                                 (gender.equalsIgnoreCase("Others") && Districtpf.genderOthers.isSelected());
            softAssert.assertTrue(isSelected, "Gender radio button not selected as expected");
            logger.info("Assertion checked: Gender radio button selected: " + gender);
            test.pass("Gender radio button selected: " + gender);
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "gender_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed: Gender radio button not selected as expected", e);
            test.fail("Gender radio button not selected as expected");
        }
        
        
        
        Districtpf.setAadhaarNo(aadhaarNo);
        try {
            softAssert.assertTrue(aadhaarNo != null && !aadhaarNo.isEmpty(), "Aadhaar number is empty");
            logger.info("Assertion checked: Aadhaar number is not empty");
            test.pass("Aadhaar number is not empty");
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "aadhaar_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed: Aadhaar number is empty", e);
            test.fail("Aadhaar number is empty");
        }
        
        
        
        WebElement reasonDropdown = Districtpf.getReasonElement();
        Select reasonDropdownElement = new Select(reasonDropdown);
        reasonDropdownElement.selectByVisibleText(reason);
        try {
            String selectedReason = reasonDropdownElement.getFirstSelectedOption().getText().trim();
            softAssert.assertEquals(selectedReason, reason, "Reason dropdown selection did not match");
            logger.info("Assertion checked: Reason dropdown selected: " + selectedReason);
            test.pass("Reason dropdown selected: " + selectedReason);
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "reason_selection_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed: Reason dropdown selection did not match", e);
            test.fail("Reason dropdown selection did not match");
        }
        
        softAssert.assertAll();
    }
    
    
    
    @And("submit the form")
    public void clickSubmit() {
        SoftAssert softAssert = new SoftAssert();
        WebDriver driver = getDriver();
        districtPageFactory Districtpf = getDistrictPageFactory();
        
        Districtpf.clickSubmit();
        
        test.info("Clicked submit in district pass");
        logger.info("Clicked submit in district pass");
        
        // Assertion to ckeck if the form displayed after submission is correct or not
        String expectedUrl = "https://webapps.tekstac.com/SeleniumApp2/Pandemic/DistrictPass.html"; 
        String actualUrl = driver.getCurrentUrl();
        
        try {
            softAssert.assertEquals(actualUrl, expectedUrl, "URL did not match after submit.");
            logger.info("Assertion checked: Submission URL matched: " + actualUrl);
            test.pass("Submission checked, URL matched: " + actualUrl);
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "submit_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed: Submission URL mismatch. Expected: " + expectedUrl + ", Actual: " + actualUrl, e);
            test.fail("Submission failed, URL mismatch. Expected: " + expectedUrl + ", Actual: " + actualUrl);
        }
        
        softAssert.assertAll();
    }
    
}