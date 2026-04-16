Feature: All test cases related to add vehicle

  @AddVehicle
  Scenario Outline: Verify add vehicle with valid payload
    Given A user has logged in access with add vehicle
    And Extract vehicle type id from vehicle type list
    And Extract contractor id from contractor list
    And Extract driver id from driver list
    And add vehicle with payload
    And Call add vehicle api
    And isApiHandled is verified as "<isApiHandled>" to test addVehicle
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addVehicle
    And statusCode is verified as <statusCode> to test addVehicle
    And message is verified "<message>" to test addVehicle

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 201        | Success |