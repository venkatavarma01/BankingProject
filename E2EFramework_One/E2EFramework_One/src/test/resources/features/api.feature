Feature: API testing for JSONPlaceholder

  Scenario: Get user details
    When User fetches user details with id 1
    Then User should receive status code 200
    And User name should be "Leanne Graham"

  Scenario: Create a new post
    When User creates a new post with title "Hello" and body "API test body"
    Then The post should be created successfully
