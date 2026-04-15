Feature: All test cases related to CompleteDraftedSalesOrder

  @CompleteDraftedSalesOrder
  Scenario Outline: Verify CompleteDraftedSalesOrder order with valid payload
    Given A user has logged in access with CompleteDraftedSalesOrder

    And CompleteDraftedSalesOrder order with payload
    And Call CompleteDraftedSalesOrder order api
    And isApiHandled is verified as "<isApiHandled>" to test CompleteDraftedSalesOrder
    And isRequestSuccess is verified as "<isRequestSuccess>" to test CompleteDraftedSalesOrder
    And statusCode is verified as <statusCode> to test CompleteDraftedSalesOrder
    And message is verified "<message>" to test CompleteDraftedSalesOrder

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 201       | Sale Order Created Successfully |