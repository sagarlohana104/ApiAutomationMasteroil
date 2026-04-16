Feature: All test cases related to list driver

  @ListDriver
  Scenario Outline: Verify list driver with valid token
    Given A user has logged in access with list driver
    And Call list driver api
    And isApiHandled is verified as "<isApiHandled>" to test listDriver
    And isRequestSuccess is verified as "<isRequestSuccess>" to test listDriver
    And statusCode is verified as <statusCode> to test listDriver
    And message is verified "<message>" to test listDriver

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200        | Success |