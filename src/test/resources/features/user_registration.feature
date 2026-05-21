Feature: User registration
  @success
  Scenario: Successful registration with valid credentials
    Given the user is on the registration page
    When the user enters correct email, password and one again
    And the user confirms the registration
    And the user is on the profile page
    Then the user registrations successfully


  @negative
  Scenario: Failed re-registration of an existing user
    Given the user is on the registration page
    When the user enters the existing email and password
    And the user confirms the registration
    Then the user sees the error message


