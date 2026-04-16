Feature: All test cases related to ListDraftedSalesOrderItems

  @ListDraftedSalesOrderItems
  Scenario Outline: Verify ListDraftedSalesOrderItems order with valid payload
    Given A user has logged in access with ListDraftedSalesOrderItems
    When the user calls the ListDraftedSalesOrderItems API with whsCode,customerReferenceId and DeliveryDate
    And isApiHandled is verified as "<isApiHandled>" to test ListDraftedSalesOrderItems
    And isRequestSuccess is verified as "<isRequestSuccess>" to test ListDraftedSalesOrderItems
    And statusCode is verified as <statusCode> to test ListDraftedSalesOrderItems
    And message is verified "<message>" to test ListDraftedSalesOrderItems

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200     |  Success |