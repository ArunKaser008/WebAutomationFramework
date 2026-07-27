@Smoke
Feature: DemoQA Home Page

  As a user
  I want to open DemoQA
  So that I can verify the application loads successfully

  Background:
    Given user launches the application

  Scenario: Verify DemoQA home page

    Then application title should be "DEMOQA"

    And current url should be "https://demoqa.com/"