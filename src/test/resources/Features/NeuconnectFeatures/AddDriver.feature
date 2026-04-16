Feature: All test cases related to add driver

  @AddDriver
  Scenario Outline: Verify add driver with valid payload
    Given A user has logged in access with add driver
    And Extract contractor id from contractor list to test add driver
    And add driver with payload
    And Call add driver api
    And isApiHandled is verified as "<isApiHandled>" to test addDriver
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addDriver
    And statusCode is verified as <statusCode> to test addDriver
    And message is verified "<message>" to test addDriver

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 201        | Success |