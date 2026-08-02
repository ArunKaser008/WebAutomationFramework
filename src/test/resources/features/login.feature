Feature: Login Feature

  @smoke1
  Scenario: Valid Login

    Given user launches OrangeHRM application
    When user enters username "Admin"
    And user enters password "admin123"
    And user clicks on Login button
    Then user should be navigated to Dashboard page

  @smoke1 @parallel
  Scenario: Invalid Login

    Given user launches OrangeHRM application
    When user enters username "Adam"
    And user enters password "admin123"
    And user clicks on Login button
    Then user should bex navigated to Dashboard page