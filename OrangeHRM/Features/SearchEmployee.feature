Feature: Search Employee

Scenario: Search Employe
Given User Launch Chrome browser
When User opens URL "https://opensource-demo.orangehrmlive.com/"
And User enters Email as "Admin" and Password as "admin123"
And Click on Login
When User navigate to PIM module
And User searches employee "John"
Then Employee name should be displayed
And close browser
