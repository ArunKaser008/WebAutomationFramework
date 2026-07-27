@Smoke
Feature: DemoQA Home Page

  As a user
  I want to launch DemoQA
  So that I can verify the home page

  Background:
    Given user launches the application

  Scenario: Verify DemoQA Home Page

    Then application title should be "DEMOQA"

    And current url should be "https://demoqa.com/"

    And home page should be displayed