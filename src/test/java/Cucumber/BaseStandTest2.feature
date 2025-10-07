@tag
Feature: Purchase the order on an e-commerce website
  I want to use this template for my feature file

  Background:
    Given I Login on Ecommerce Page

  @BaseStandTest2
  Scenario Outline: Positive Test of Submitting the order
    Given Logged in with username "<username>" and password "<password>"
    When I add product "<product1>" to cart
    And I add product "<product2>" to cart
    And Checkout and submit the order
    Then "THANKYOU FOR THE ORDER." message is displayed on the confirmation page

    Examples:
      | username                     | password   | product1    | product2        |
      | mamarwaheedibrahim@gmail.com | Tag142019 | ZARA COAT 3 | ADIDAS ORIGINAL |
