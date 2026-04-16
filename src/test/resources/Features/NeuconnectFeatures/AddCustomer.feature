Feature: All add customer test cases related;

  @AddCustomer
  Scenario Outline: Verify add customer with valid payload
    Given A user has logged in access with add customer
    And Extract province id from province list to test add customer
    And Extract city id from city list
    And  add customer with  payload
    And Call add customer api
    And Call customer list api
    And isApiHandled is verified as "<isApiHandled>" to test addCustomer
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addCustomer
    And statusCode is verified as <statusCode> to test addustomer
    And message is verified "<message>" to test addcustomer

    Examples:
 | isApiHandled | isRequestSuccess | statusCode | message |
 | TRUE         | TRUE             | 201       | Customer Added Successfull.|