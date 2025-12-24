Feature: Login functionality for omrbranch.com
  Scenario: Valid login with correct credentials
    Given user is on the login page
    When user enters valid username and password
    And clicks on the login button
    Then user should be navigated to the dashboard successfully