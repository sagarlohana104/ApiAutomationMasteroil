Feature: All test cases related to add item;

  @AddItem
  Scenario Outline: Verify add item with valid payload
    Given A user has logged in access with add item
    And add item with payload
    And Call add item api
    And isApiHandled is verified as "<isApiHandled>" to test addItem
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addItem
    And statusCode is verified as <statusCode> to test addItem
    And message is verified "<message>" to test addItem

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200        | Success |