Feature: Login functionality

  Scenario: Valid Login
    Given User is on the login page
    When User enters username "student" and password "Password123"
    And User clicks on the login button
    Then User should be logged in successfully
