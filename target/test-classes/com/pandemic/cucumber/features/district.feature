@District
Feature: Test Automation on State Pass
	
	Background:
		Given I am on the District Pass page
		
	Scenario Outline: I want to click submit
		When I Fill in the following details from Excel sheet <row> 
		And submit the form
	
		Examples:
      	| row 	|
     	| 1   	|
     	| 2   	|
     	| 3   	|
     	| 4  	|
     	| 5   	|
     	| 6   	|
     	| 7  	|
     	| 8   	|
     	| 9  	|
     	| 10   	|
     	| 11 	|
     	| 12 	|
		| 13   	|
		| 14   	|
		| 15   	|
		| 16   	|