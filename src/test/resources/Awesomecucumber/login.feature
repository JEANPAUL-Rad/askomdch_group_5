Feature: Login Functionality

  In order to purchase products
  As a registered Askohmdch customer
  I want to log in successfully

Scenario Outline: Successful login with valid credentials
  Given I am on the login page
  When I log in with username "<username>" and password "<password>"
  Then I should be redirected to the dashboard page

  Examples:
  | username | password |
  | Izere    | Izere    |
  | Aly      | Aly      |
