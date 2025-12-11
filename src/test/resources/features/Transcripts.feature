Feature: Verify Transcript Activity Status

  Scenario Outline: Verify status of a training activity in user's transcript
    Given User logs in as a learner
    When User navigates to Transcript page
    When User searches for activity "<activity>" in transcript
    Then Verify the activity "<activity>" status in transcript

  Examples:
    | activity                     |
    | Company Orientation Part II  |
         
