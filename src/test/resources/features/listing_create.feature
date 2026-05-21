Feature: User creates an ad
  @success
  Scenario: Successful creating an ad
    Given the user has a valid account
    When the user is on the main page
    And the user logs in with correct email and password
    And the user is on the profile page
    And the user add a new ad
    And the user enters correct information about the product
    And the user confirms the creation of the ad
    And the user is on the profile page
    Then the user sees the adding ad