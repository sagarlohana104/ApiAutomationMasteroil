Feature: All test cases are list city related endpoint

  @ListCity
  Scenario Outline: Verify list all city with valid payload
    Given A user has logged in access with list city
    When List city api called
    And isApiHandled is verified as "<isApiHandled>" to test ListCity
    And isRequestSuccess is verified as "<isRequestSuccess>" to test listCity
    And statusCode is verified as <statusCode> to test list city
    And message is verified "<message>" to test list city

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200        | Success |