Feature: User Registration
  In order to use the Askomdch application
  As a new user
  I want to register successfully

  Background:
    Given I am on the registration page

  Scenario: Successful registration with valid credentials
    When I register with username "Lake", email "lake@gmail.com" and password "12345"
    Then I should be redirected to the Account page
    And I should see a welcome message with "Lake"


  Scenario Outline: Registration with invalid credentials
    When I register with invalid "<username>", "<email>" and "<password>"
    Then The appropriate error message should display "<error_message>"

    Examples:
      |username|      email    |password|error_message                                |
      |        |pack@gmail.com |pack1@  |Error: Please enter a valid account username.|
      |Lionel  |               |Lionel@ |Error: Please provide a valid email address. |
      |Mack    |mack@gmail.com |        |Error: Please enter an account password.     |
      |        |               |        |Error: Please provide a valid email address. |
