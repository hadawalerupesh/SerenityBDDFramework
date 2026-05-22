Feature: Facebook Login

Scenario: Verify Facebook Login Page

Given User launches facebook application
When User enters username and password
And User clicks login button
Then User should see facebook home page title
