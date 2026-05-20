Feature: Add Employee

Scenario: Add new Employee
Given User Launch Chrome browser
When User opens URL "https://opensource-demo.orangehrmlive.com/"
And User enters Email as "Admin" and Password as "admin123"
And Click on Login
When User navigate to PIM module
And User click on Add Employee
And User enters employee details "Jhon" "Doe"
Then Employee should be added succesfully
And close browser


