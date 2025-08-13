@Virus
Feature: Test automation on Virus Test
	
	Background:
		Given I am on the virus test page
	
    Scenario: Fill valid details in Virus page - Test Case 1
    	When I click on "Yes" radio button for age above 
    	And I click on "No" radio button for age below 
    	And I select "Alone" from the dropdown
    	And I click "Yes" radio button for contact with cases
    	And I select "Feeling tired or week" 
    	Then Click submit

    Scenario: Fill valid details in Virus page - Test Case 2
    	When I click on "Yes" radio button for age above 
    	And I click on "No" radio button for age below 
    	And I select "Family" from the dropdown
    	And I click "No" radio button for contact with cases
    	And I select "Persistent cough" 
    	Then Click submit

    Scenario: Fill valid details in Virus page - Test Case 3
    	When I click on "No" radio button for age above 
    	And I click on "Yes" radio button for age below 
    	And I select "Alone" from the dropdown
    	And I click "Yes" radio button for contact with cases
    	And I select "Runny nose, Persistent cough" 
    	Then Click submit

    Scenario: Fill valid details in Virus page - Test Case 4
    	When I click on "No" radio button for age above 
    	And I click on "Yes" radio button for age below 
    	And I select "Family" from the dropdown
    	And I click "Yes" radio button for contact with cases
    	And I select "Head ache" 
    	Then Click submit

    Scenario: Fill valid details in Virus page - Test Case 5
    	When I click on "Yes" radio button for age above 
    	And I click on "No" radio button for age below 
    	And I select "Alone" from the dropdown
    	And I click "No" radio button for contact with cases
    	And I select "Loss of taste or smell, Runny nose, Head ache" 
    	Then Click submit
      	
	Scenario: Submit the empty form 
		Then Click submit