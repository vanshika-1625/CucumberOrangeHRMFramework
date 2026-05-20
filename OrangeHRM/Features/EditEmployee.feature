Feature: Edit Employee 

Scenario: Edit Employee detials
Given User Launch Chrome browser
When User opens URL "https://opensource-demo.orangehrmlive.com/"
And User enters Email as "Admin" and Password as "admin123"
And Click on Login
When User navigate to PIM module
And User searches employee "John"
And User clicks on Edit Employee
And User updates last name to "Smith"
Then Employee details should be updated
And close browser

