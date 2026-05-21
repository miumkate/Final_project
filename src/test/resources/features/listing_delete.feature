Feature: User deletes the ad
  @success
  Scenario: Successful deleting the ad
    Given the user has a valid account and adding product
    When the user is on the main page
    And the user logs in with correct email and password
    And the user is on the profile page
    And the user selects the ad
    And the user deletes the ad
    And the user is on the profile page
    Then the user sees the ad is deleted