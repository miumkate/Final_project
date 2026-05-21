Feature: User edits the ad
  @success
  Scenario: Successful editing the ad
    Given the user has a valid account and adding product
    When the user is on the main page
    And the user logs in with correct email and password
    And the user is on the profile page
    And the user selects the ad
    And the user edits the product information
    And the used saves the changes
    And the user is on the profile page
    Then the user sees the editing ad