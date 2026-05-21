@success
Feature: User Login
 Scenario: Successful login with valid credentials
   Given the user has a valid account
   When the user is on the main page
   And the user logs in with correct email and password
   Then the user logs successfully