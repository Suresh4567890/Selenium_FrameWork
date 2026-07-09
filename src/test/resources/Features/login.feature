Feature: Login functionality on Guru99 demo website

  Scenario Outline: Successful login with valid credentials
    Given User am on the Guru99 demo website login page
    When User enter valid username <username>
    And User enter valid password <password>
    When User click on the login button
    Then User should be logged in successfully

    Examples: 
      | username   | password |
      | mngr559535 | jYsEgeb  |
   