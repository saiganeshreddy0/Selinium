package com.pandemic.cucumber.pagebeam;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class VirusPageFactory {
	
	public WebDriver driver;
	public Map<String, WebElement> symptomMap;
	
	public VirusPageFactory() {
		
	}
	
	public VirusPageFactory(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		symptomMap = new HashMap<>();
        symptomMap.put("Feeling tired or week", feelingTired);
        symptomMap.put("Persistent cough", persistentCough);
        symptomMap.put("Runny nose", runnyNose);
        symptomMap.put("Head ache", headache);
        symptomMap.put("Loss of taste or smell", lossOfTaste);
	}
	
	// Click submit
	@FindBy(id="VirusTest") public WebElement submitButton;
	
	// Age above 60 YES
	@FindBy(id="aboveyes") public WebElement age_above_60_yes;
	
	// Age above 60 NO
	@FindBy(id="aboveno") public WebElement age_above_60_no;
	
	// Age below 10 YES
	@FindBy(id="belowyes") public WebElement age_below_10_yes;
	
	// Age below 10 NO
	@FindBy(id="belowno") public WebElement age_below_10_no;
	
	// Living Situation Dropdown
	@FindBy(id="livingwith") public WebElement livingSituationElement;
	
	// Contact with cases YES
	@FindBy(id="contactyes") public WebElement contactWith_yes;

	// Contact with cases YES
	@FindBy(id="contactno") public WebElement contactWith_no;
	
	// Feeling Tired or week
	@FindBy(id="symptom1") public WebElement feelingTired;
	
	// persistent cougn
	@FindBy(id="symptom2") public WebElement persistentCough;
		
	// runny nose
	@FindBy(id="symptom3") public WebElement runnyNose;
		
	// headache
	@FindBy(id="symptom4") public WebElement headache;
	
	// loss of taste
	@FindBy(id="symptom5") public WebElement lossOfTaste;
		
	// clicks the submit button
	public void clickSubmitButton() {
		submitButton.click();
	}
	
	// checks the Radio Buttons for Age Above 60
	public void selectAgeAbove60(String choice) {
		if (choice.equalsIgnoreCase("Yes")) {
			age_above_60_yes.click();
		} else if (choice.equalsIgnoreCase("No")) {
			age_above_60_no.click();
		} else {
			throw new IllegalArgumentException("Invalid input: " +choice);
		}
	}
	
	// checks the Radio Buttons for Age Below 10
	public void selectAgeBelow10(String choice) {
		if (choice.equalsIgnoreCase("YES")) {
			age_below_10_yes.click();
		} else if (choice.equalsIgnoreCase("NO")) {
			age_below_10_no.click();
		} else {
			throw new IllegalArgumentException("Invalid input: " +choice);
		}
	}
	
	// selects livinig situation dropdown
	public void selectLivingSituation(String situation) {
		Select dropdown = new Select(livingSituationElement);
		dropdown.selectByVisibleText(situation);
	}
	
	public WebElement getLivingSituation() {
		return livingSituationElement;
	}
	
	// selects contact with confirmed cases radio buttons
	public void selectContactWithCases(String choice) {
		if (choice.equalsIgnoreCase("Yes")) {
			contactWith_yes.click();
		} else if (choice.equalsIgnoreCase("No")) {
			contactWith_no.click();
		} else {
			throw new IllegalArgumentException("Invalid input: " +choice);
		}
	}
	
	// selects symptoms
    public void selectSymptoms(String symptom) {
        WebElement checkbox = symptomMap.get(symptom);
        if (checkbox != null && !checkbox.isSelected()) {
            checkbox.click();
        } else if (checkbox == null) {
            throw new IllegalArgumentException("Invalid input: " + symptom);
        }
    }
}
