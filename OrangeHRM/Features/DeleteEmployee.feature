Feature: Delete Employee 

Scenario: Delete Employee
Given User Launch Chrome browser
When User opens URL "https://opensource-demo.orangehrmlive.com/"
And User enters Email as "Admin" and Password as "admin123"
And Click on Login
When User navigate to PIM module
And User searches employee "Jhon"
And User deletes employee
And close browser
