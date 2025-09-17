Feature: Error Validation
  @Error
  Scenario Outline: Error Validation Scenario
    Given I landed on eComm page
    When Logged with name <name> and password <password>
    Then "Incorrect email or password." error message displayed

    Examples:
    |name                    |password|
    |poonamprasad94@gmail.com|Test@1  |