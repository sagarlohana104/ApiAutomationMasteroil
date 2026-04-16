Feature: All test cases related to create sales order

  @CreateSalesOrder
  Scenario Outline: Verify create sales order with valid payload
    Given A user has logged in access with create sales order
    And Extract Customer code from list all customer api
    And Extract warehouse code from warehouse list
    And Item code extract from item list
    And create sales order with payload
    And Call create sales order api
    And isApiHandled is verified as "<isApiHandled>" to test createSalesOrder
    And isRequestSuccess is verified as "<isRequestSuccess>" to test createSalesOrder
    And statusCode is verified as <statusCode> to test createSalesOrder
    And message is verified "<message>" to test createSalesOrder

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 201       | Sale Order Created Successfully |