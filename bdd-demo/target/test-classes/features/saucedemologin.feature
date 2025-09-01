Feature: SauceDemo Login Tests

  Scenario: Valid login to SauceDemo
    Given user is on SauceDemo login page
    When user enters valid SauceDemo credentials
    And user clicks login button
    Then user lands on SauceDemo inventory page
