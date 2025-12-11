Feature: Learner Login

  Scenario: Learner logs in successfully
    Given User logs in as a learner
    Then Home page title should be validated
