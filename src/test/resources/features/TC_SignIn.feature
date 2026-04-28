Feature: Amazon Login

  Scenario: Login with valid email
    Given user is on Amazon homepage
    When user clicks on sign in
    And user enters email "pallavi292555@gmail.com"
    And clicks on continue
