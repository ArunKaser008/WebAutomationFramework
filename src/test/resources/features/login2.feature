Feature: Login Feature 2

  @parallel
  Scenario: Login Again

    Given user launches OrangeHRM application
    When user enters username "Admin"
    And user enters password "admin123"
    And user clicks on Login button
    Then user should be navigated to Dashboard page