Feature: All add city test cases related;

  @addCity
  Scenario Outline: Verify add city with valid payload
    Given A user has logged in access with add city
    And Extract province id from province list
    And  add city payload with cityName and provinceId
    And Call add city api
    And Call city list api
    And isApiHandled is verified as "<isApiHandled>" to test addCity
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addCity
    And statusCode is verified as <statusCode> to test add city
    And message is verified "<message>" to test add city

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 201        | Success |