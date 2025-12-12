Feature: Create jobs Record Automation in orange HRM

Background: Common Steps
    
    When User opens URL "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"


Scenario: TC01 Add jobs Record
	And User enters username as "Admin" and password as "admin123"
    Then Navigate to jobs Page
    When Add jobs Records with SNAME as "analyst1" SDESCRP as "developer1" SNOTE as "coder1"
    When Click on logout button
    
@name   
Scenario: TC02 Add jobs Record
	And User enters username as "Admin" and password as "admin123"
    Then Navigate to jobs Page
    When Add jobs Records with SNAME as "analyst2" SDESCRP as "developer2" SNOTE as "coder2"
    When Click on logout button
    
@smoke    
Scenario: TC03 Add jobs Record
	And User enters username as "Admin" and password as "admin123"
    Then Navigate to jobs Page
    When Add jobs Records with SNAME as "analyst3" SDESCRP as "developer3" SNOTE as "coder3"
    When Click on logout button
   