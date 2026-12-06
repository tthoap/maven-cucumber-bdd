@login
Feature: Facebook login page

  @no_param
  Scenario: Scenario have no parameter
    Given Open facebook app
    Then Input to username textbox
    And Input to password textbox
    And Click submit button
    #Then verify ...
    And Close Application

  @param
  Scenario: Scenario have  parameter
    Given Open facebook app
    Then Input to username textbox with "hoatran@gmail.com"
    And Input to password textbox with "1234"
    And Click submit button
    #Then verify ...
    And Close Application

  @multiple_param
  Scenario: Scenario have  parameter
    Given Open facebook app
    Then Input to username textbox with "abc@gmail.com" and password textbox with "1234"
    And Click submit button
    And Close Application

  @datatable_step
  Scenario Outline: Create new customer with email <Username> and <Password>
    Given Open facebook app
    Then Input to username and password
      | Username   | Password   | Address
      | <Username> | <Password> | <Username>
    And Click submit button
    Then Verify submitted infor displayed
      | Username   | Address    |
      | <Username> | <Username> |

    And Close Application
    Examples:
      | Username         | Password | City | Username  | Phone
      | anhduy@gmail.com | 123456   | HCM  | Lai Thieu | +84971909878 |
