package com.pandemic.cucumber.pagebeam;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class districtPageFactory {
	
	public WebDriver driver;
	
	public districtPageFactory(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	// submit button
	@FindBy(id="submitDistrict") private WebElement submitDistrict;
	
	// name element
	@FindBy(id="name") private WebElement nameElement;
	
	// email element
	@FindBy(id="email") private WebElement emailElement;
	
	// aadhaar element
	@FindBy(id="aadhaar") private WebElement aadhaarNoElement;
	
	// district element
	@FindBy(id="district") private WebElement districtElement;
	
	// gender male
	@FindBy(id="Gender_0") public WebElement genderMale;
	
	// gender female
	@FindBy(id="Gender_1") public WebElement genderFemale;
	
	// gender others
	@FindBy(id="Gender_2") public WebElement genderOthers;
	
	// reason element
	@FindBy(id="reason") private WebElement reasonElement;
	
	// mobile number parts
	@FindBy(id="mobile1") private WebElement Number1;
	@FindBy(id="mobile2") private WebElement Number2;
	@FindBy(id="mobile3") private WebElement Number3;
	
	// click submit button
	public void clickSubmit() {
		submitDistrict.click();
	}
	
	// sets name
	public void setName(String name) {
		nameElement.sendKeys(name);
	}
	
	// sets mobile
	public void setMobile(String part1, String part2, String part3) {
		Number1.sendKeys(part1);
		Number2.sendKeys(part2);
		Number3.sendKeys(part3);
	}
	
	// sets email
	public void setEmail(String email) {
		emailElement.sendKeys(email);
	}
	
	// sets aadhaar no
	public void setAadhaarNo(String aadhaarNo) {
		aadhaarNoElement.sendKeys(aadhaarNo);
	}
	
	// gets district element
	public WebElement getDistrictElement() {
		return districtElement;
	}
	
	// sets gender
	public void setGender(String gender) {
		if (gender.equalsIgnoreCase("Male")) {
			genderMale.click();
		} else if (gender.equalsIgnoreCase("Female")) {
			genderFemale.click();
		} else if (gender.equalsIgnoreCase("Others")){
			genderOthers.click();
		} else {
			throw new IllegalArgumentException("Invalid input: " +gender);
		}
	}
	
	// gets reason element
	public WebElement getReasonElement() {
		return reasonElement;
	}
		
}

	
