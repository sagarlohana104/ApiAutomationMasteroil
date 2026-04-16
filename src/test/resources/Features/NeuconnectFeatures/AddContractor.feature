Feature: All test cases related to add contractor

  @AddContractor
  Scenario Outline: Verify add contractor with valid payload
    Given A user has logged in access with add contractor
    And add contractor with payload
    And Call add contractor api
    And isApiHandled is verified as "<isApiHandled>" to test addContractor
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addContractor
    And statusCode is verified as <statusCode> to test addContractor
    And message is verified "<message>" to test addContractor

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 201        | Success |