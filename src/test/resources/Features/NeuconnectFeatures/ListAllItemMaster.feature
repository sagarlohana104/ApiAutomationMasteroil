Feature: List all item master data

  @ListAllItemMaster
  Scenario Outline: Verify user can fetch all item master records
    Given A user has logged into the system
    When the user calls the listAllItemMaster API
    And isApiHandled should be "<isApiHandled>" to test all item list
    And isRequestSuccess should be "<isRequestSuccess>" to test all item list
    And statusCode is verified as <statusCode> to test all item list
    And message is verified "<message>" to test all item list

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message|
      | true        | true         | 200            |   Success  |