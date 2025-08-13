package com.pandemic.cucumber.definations;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.pandemic.cucumber.pagebeam.VirusPageFactory;
import com.pandemic.cucumber.setup.ConfigFileReader;
import com.pandemic.cucumber.setup.DriverSetup;
import com.pandemic.cucumber.utils.ExtentReportManager;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class virusTest {

    public static WebDriver getDriver() {
        return DriverSetup.getDriver();
    }
    
    public static VirusPageFactory getVirusPageFactory() {
        return new VirusPageFactory(getDriver());
    }
    
    public static ConfigFileReader file;
    public static final Logger logger = LogManager.getLogger(virusTest.class);

    public static ExtentReports extent = ExtentReportManager.getInstance();
    public static ExtentTest test;

    
    @Given("I am on the virus test page")
    public void go_to_page() {
        file = new ConfigFileReader();
        WebDriver driver = getDriver();
        driver.get(file.getVirusUrl());
        logger.info("Initiating Driver and navigating to virus test page");
        test = extent.createTest("Virus Test Scenario: " + driver.getTitle());
        test.info("Navigated to virus test page");
    }

    
    @When("I click on {string} radio button for age above")
    public void select_radio_button_AgeAbove60(String option) {
        SoftAssert softAssert = new SoftAssert();
        WebDriver driver = getDriver();
        VirusPageFactory Viruspf = getVirusPageFactory();
        
        Viruspf.selectAgeAbove60(option);
        logger.info("Clicked Age above 60: " + option);
        test.info("Selected Age above 60: " + option);
        
        try {
            boolean isSelected = option.equalsIgnoreCase("Yes") ? Viruspf.age_above_60_yes.isSelected() : Viruspf.age_above_60_no.isSelected();
            softAssert.assertTrue(isSelected, "Radio button for age above 60 not selected as expected");
            
            logger.info("Assertion checked: Age above 60 radio button selected: " + option);
            test.pass("Age above 60 radio button checked: " + option);
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "age_above_60_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed for Age above 60 radio button: " + option, e);
            test.fail("Age above 60 radio button selection failed: " + option);
        }
        
        softAssert.assertAll();
    }

    
    @And("I click on {string} radio button for age below")
    public void select_radio_button_AgeBelow10(String option) {
        SoftAssert softAssert = new SoftAssert();
        WebDriver driver = getDriver();
        VirusPageFactory Viruspf = getVirusPageFactory();
        
        Viruspf.selectAgeBelow10(option);
        
        logger.info("Clicked Age below 10: " + option);
        test.info("Selected Age below 10: " + option);
        
        try {
            boolean isSelected = option.equalsIgnoreCase("Yes") ? Viruspf.age_below_10_yes.isSelected() : Viruspf.age_below_10_no.isSelected();
            softAssert.assertTrue(isSelected, "Radio button for age below 10 not selected as expected");
            logger.info("Assertion checked: Age below 10 radio button selected: " + option);
            test.pass("Age below 10 radio button checked: " + option);
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "age_below_10_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed for Age below 10 radio button: " + option, e);
            test.fail("Age below 10 radio button selection failed: " + option);
        }
        
        softAssert.assertAll();
    }

    
    @And("I select {string} from the dropdown")
    public void selectLivingSituation(String livingSituation) {
        SoftAssert softAssert = new SoftAssert();
        WebDriver driver = getDriver();
        VirusPageFactory Viruspf = getVirusPageFactory();
        
        Viruspf.selectLivingSituation(livingSituation);
        
        logger.info("Selected living situation: " + livingSituation);
        test.info("Selected living situation: " + livingSituation);
        
        try {
            WebElement dropdownElement = Viruspf.getLivingSituation();
            softAssert.assertTrue(dropdownElement.isDisplayed(), "Dropdown element is not visible");
            Select dropdown = new Select(dropdownElement);
            String selectedOption = dropdown.getFirstSelectedOption().getText().trim();
            softAssert.assertEquals(selectedOption, livingSituation, "Selected dropdown option did not match");
            logger.info("Assertion checked: Dropdown value selected: " + selectedOption);
            test.pass("Dropdown value checked: " + selectedOption);
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "dropdown_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed for dropdown selection: " + livingSituation, e);
            test.fail("Dropdown selection failed: " + livingSituation);
        }
        
        softAssert.assertAll();
    }

    
    @And("I click {string} radio button for contact with cases")
    public void select_radio_button_contactWithCases(String option) {
        SoftAssert softAssert = new SoftAssert();
        WebDriver driver = getDriver();
        VirusPageFactory Viruspf = getVirusPageFactory();
        
        Viruspf.selectContactWithCases(option);
        
        logger.info("Clicked contact with cases: " + option);
        test.info("Selected contact with cases: " + option);
        
        try {
            boolean isSelected = option.equalsIgnoreCase("Yes") ? Viruspf.contactWith_yes.isSelected() : Viruspf.contactWith_no.isSelected();
            softAssert.assertTrue(isSelected, "Radio button for contact with cases not selected as expected");
            logger.info("Assertion checked: Contact with cases radio button selected: " + option);
            test.pass("Contact with cases radio button checked: " + option);
        } catch (AssertionError e) {
            String screenshotPath = ExtentReportManager.takeScreenshot(driver, "contact_with_cases_fail");
            if (screenshotPath != null) {
                test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
            }
            logger.error("Assertion failed for contact with cases radio button: " + option, e);
            test.fail("Contact with cases radio button selection failed: " + option);
        }
        
        softAssert.assertAll();
    }

    
    @And("I select {string}")
    public void selectSymptoms(String symptomList) {
        SoftAssert softAssert = new SoftAssert();
        WebDriver driver = getDriver();
        VirusPageFactory Viruspf = getVirusPageFactory();
        
        String[] symptoms = symptomList.split(",");
        for (String symptom : symptoms) {
            String trimmedSymptom = symptom.trim();
            Viruspf.selectSymptoms(trimmedSymptom);
            
            logger.info("Selected symptom: " + trimmedSymptom);
            test.info("Selected symptom: " + trimmedSymptom);
            try {
                WebElement checkbox = Viruspf.symptomMap.get(trimmedSymptom);
                softAssert.assertNotNull(checkbox, "Symptom checkbox not found: " + trimmedSymptom);
                softAssert.assertTrue(checkbox.isSelected(), "Symptom checkbox not selected: " + trimmedSymptom);
                logger.info("Assertion checked: Symptom checkbox selected: " + trimmedSymptom);
                test.pass("Symptom checkbox checked: " + trimmedSymptom);
            } catch (AssertionError e) {
                String screenshotPath = ExtentReportManager.takeScreenshot(driver, "symptom_" + trimmedSymptom + "_fail");
                if (screenshotPath != null) {
                    test.fail("Failure screenshot:").addScreenCaptureFromPath(screenshotPath);
                }
                logger.error("Assertion failed for symptom checkbox: " + trimmedSymptom, e);
                test.fail("Symptom checkbox selection failed: " + trimmedSymptom);
            }
        }
        softAssert.assertAll();
    }

    
    @Then("Click submit")
    public void click_submit() {
        SoftAssert softAssert = new SoftAssert();
        WebDriver driver = getDriver();
        VirusPageFactory Viruspf = getVirusPageFactory();
        
        Viruspf.clickSubmitButton();
        
        logger.info("Clicked submit button");
        test.info("Clicked submit button");
        
        String expectedUrl = "https://webapps.tekstac.com/SeleniumApp2/Pandemic/Test.html"; 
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
