Feature: All test cases related to list all contractors

  @ListAllContractors
  Scenario Outline: Verify list all contractors
    Given A user has logged in access with list contractors
    When Call list all contractors api
    And isApiHandled is verified as "<isApiHandled>" to test listAllContractors
    And isRequestSuccess is verified as "<isRequestSuccess>" to test listAllContractors
    And statusCode is verified as <statusCode> to test listAllContractors
    And message is verified "<message>" to test listAllContractors

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200        | Success |