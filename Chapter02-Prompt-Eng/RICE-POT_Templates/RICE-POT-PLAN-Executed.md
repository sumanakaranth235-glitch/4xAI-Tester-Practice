Test Plan: Salesforce Login Automation
1. Objective
Validate the Salesforce login page using an enterprise-grade Selenium Java + TestNG automation framework built with Page Object Model and PageFactory. The suite will verify both successful and unsuccessful login scenarios with XPath-only locators, explicit waits, reusable methods, and robust error handling.

2. Scope
In scope:

Login page UI elements
Valid login scenario
Invalid login scenario
Empty field validation
Incorrect password validation
Locked/invalid account handling
Remember me checkbox behavior
Basic post-login verification
Out of scope:

Full Salesforce CRM navigation beyond the login flow
Non-login modules
Cross-browser regression beyond the chosen execution browser
Performance/load testing
3. Test Environment
Browser: Chrome
Tool stack: Selenium WebDriver, Java, Maven, TestNG
Framework style: Page Object Model with PageFactory
Locator strategy: XPath only
Synchronization: WebDriverWait and implicit waits only
Reporting: TestNG reports and logging
Environments: external URL and staging URL support through configurable test data
4. Test Data
Prepare datasets for:

Valid user credentials
Invalid email format
Wrong password
Empty username
Empty password
Both fields empty
Locked account / disabled account
Remember me scenario using a known valid user
Use externalized configuration for environment URLs and credentials to keep script reusable across environments.

5. Automation Design
Create a LoginPage class with:
XPath-based element definitions
Constructor with PageFactory initialization
Reusable methods such as enterUsername, enterPassword, clickLogin, loginAs, clearFields, verifyErrorMessage
Create a BaseTest class with:
Driver setup and teardown
URL launch logic
Wait configuration
Common exception capture and reporting
Create 2 TestNG test classes:
ValidLoginTest
InvalidLoginTest
6. Test Cases
A. Valid Login Test Cases
Successful login with valid username and valid password
Expected: User lands on home/dashboard page
Expected: Login form is no longer displayed
Successful login with remember me selected
Expected: User remains authenticated after relaunch, if the application behavior allows it
Successful login using external/staging URL
Expected: Correct page loads and login works as expected
B. Invalid Login Test Cases
Empty username and password
Expected: Validation error appears
Empty username with valid password
Expected: Validation message for username required
Valid username with empty password
Expected: Validation message for password required
Invalid username and valid password
Expected: Error message displayed
Valid username and invalid password
Expected: Error message displayed
Invalid username and invalid password
Expected: Error message displayed
Locked user account
Expected: Account lockout message or restricted access notice
Incorrect email format
Expected: Input validation or login error is triggered
Login attempt after multiple failed tries
Expected: Security message or lockout state as per application behavior
7. Test Execution Strategy
Run valid login tests first to confirm happy path
Run invalid login tests second to validate error handling and UI messaging
Use assertions for:
URL change
Page title or landing page element
Validation text
Error banner visibility
Login button state behavior
8. Validation Rules
No Thread.sleep usage
No CSS selectors
No ID or name-based locators
All element interactions through WebDriverWait
Use structured try-catch blocks for critical operations
Assertions must validate real UI behavior, not assumptions
Framework should be modular, readable, and reusable
9. Exit Criteria
The automation is considered ready when:

All valid login scenarios pass
All invalid login scenarios pass
No stale element or synchronization issues remain
Error handling covers login failure flows consistently
Maven build and TestNG suite execute successfully
Reports clearly show pass/fail status for each test case
10. Deliverables
1 Page Object file
2 TestNG test scripts
Maven project structure
Enterprise-grade login automation suite aligned to the provided requirement
If you want, I can turn this test plan into a full Selenium Java TestNG framework next.