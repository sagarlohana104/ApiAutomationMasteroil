Feature: All test cases are list province related endpoint

  @ListProvince
  Scenario Outline: Verify list all province with valid payload
    Given A user has logged in access with list province
    When List province api called
    And isApiHandled is verified as "<isApiHandled>" to test ListProvince
    And isRequestSuccess is verified as "<isRequestSuccess>" to test listProvince
    And statusCode is verified as <statusCode> to test list province
    And message is verified "<message>" to test list province

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200        | Success |