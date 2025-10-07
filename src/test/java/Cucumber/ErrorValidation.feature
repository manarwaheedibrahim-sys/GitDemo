
@tag
Feature: Purchase the order on an e-commerce website
  I want to use this template for my feature file

  Background:
    Given I Login on Ecommerce Page

  @ErrorValidation
  Scenario Outline: Title of your scenario outline
    Given Logged in with username "<username>" and password "<password>"
    When "Incorrect email or password." message is displayed on the login page

    Examples:
      | username                     | password   |
      | mamarwaheedibrahim@gmail.com | Tag1420 |
