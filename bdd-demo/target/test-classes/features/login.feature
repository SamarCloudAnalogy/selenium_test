Feature: Test the login functionality of OrangeHRM

  Scenario: Test the valid login
    Given user is on login page
    When user enters username and password
    And user click on login button
    Then user land on home page
Scenario: Test the invalid login
  Given user is on login page
  When user enters invalid username and password
  And user click on login button
  Then user see error message