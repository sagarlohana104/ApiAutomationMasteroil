Feature: All test case related to list all businesstypeof user


  @listAllBusinesType
  Scenario Outline: Verify test cases list all business type
    Given A user has logged in access with list all business type
    When call list all business partner to user api
    And isApiHandled is verified as "<isApiHandled>" list all business type
    And isRequestSuccess is verified as "<isRequestSuccess>" to list all business type
    And statusCode is verified as <statusCode> to test list all business type
    And message is verified "<message>" to test list all business type


    Examples:
      |  isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200        | Success |