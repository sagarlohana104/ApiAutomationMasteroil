Feature: All test cases related to list all vehicle types

  @ListAllVehicleTypes
  Scenario Outline: Verify list all vehicle types
    Given A user has logged in access with list vehicle types
    When Call list all vehicle types api
    And isApiHandled is verified as "<isApiHandled>" to test listVehicleTypes
    And isRequestSuccess is verified as "<isRequestSuccess>" to test listVehicleTypes
    And statusCode is verified as <statusCode> to test listVehicleTypes
    And message is verified "<message>" to test listVehicleTypes

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200        | Success |