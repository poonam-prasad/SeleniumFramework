Feature: Purchase order from ecomm website

  Background:
    Given I landed on eComm page
    @Regression
  Scenario Outline: Positive test for submitting order
    Given Logged with name <name> and password <password>
    When I add product <product> to cart
    And Checkout <product> and submit order
    Then "THANKYOU FOR THE ORDER." message is displayed

    Examples:
    |name                    |password|product        |
    |poonamprasad94@gmail.com|Test@123|ADIDAS ORIGINAL|
    |TestingSonam@gmail.com  |Test@123|ADIDAS ORIGINAL|
