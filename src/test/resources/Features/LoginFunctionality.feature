Feature: Login functionality test
  @Run @UI
  Scenario: Positive login page testing
    Given user insert username
    And user insert password
    When user clicks on Login button
    Then user is redirect to homepage
#    And user clicks on Logout button
#    And user insert username
#    And user insert password