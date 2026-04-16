Feature: All test cases related to the list all customer;


  @ListAllCustomer
  Scenario Outline: Verfiy list all customer
    Given a user is logged in with access to list customer
    When call list all customer api
    And isApiHandled is verified as "<isApiHandled>" to list all customer
    And isRequestSuccess is verified as "<isRequestSuccess>" to list all customer
    And statusCode is verified as <statusCode> to test list call customer
    And message is verified "<message>" to test list all customer


    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200      | Success |