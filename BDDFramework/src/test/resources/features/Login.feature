Feature: Login Feature

  Scenario: Successful login with valid credentials
    Given User is on login page
    When User enters username "student" and password "Password123"
    And Clicks on login button
    Then User should see success message
    And User logs out from application
