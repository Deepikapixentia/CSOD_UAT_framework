Feature: Search and Launch Training

As a Learner
I want to be able to search for a course and initiate the appropriate action
So that I can launch, register, or request training

Scenario: Learner searches and launches a training
Given User logs in as a learner
When User searches for course "Company Orientation Part II"
Then User launches or registers the course successfully