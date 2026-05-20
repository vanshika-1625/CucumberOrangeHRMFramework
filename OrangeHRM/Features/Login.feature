Feature: Login 

Scenario: Successful Login with Valid Credentials 
	Given User Launch Chrome browser 
	When User opens URL "https://opensource-demo.orangehrmlive.com/" 
	And User enters Email as "admin" and Password as "admin123" 
	And Click on Login 
	Then Validate Login 
	When User click on Log out link 
	Then close browser 	

Scenario Outline: Login Data Driven
    Given User Launch Chrome browser 
	When User opens URL "https://opensource-demo.orangehrmlive.com/" 
	And User enters Email as "<email>" and Password as "<password>" 
	And Click on Login 
	Then Validate Login 
	Then close browser
	
Examples:
| email  | password |
| admin  | admin123 |
| admin1 | admin123 |