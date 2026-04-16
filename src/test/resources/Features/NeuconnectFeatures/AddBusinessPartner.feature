Feature:All Add Business Partner and vendor


  @AddBusinesspartner
  Scenario Outline: Verify AddBusinessPartner all with valid payload
    Given a user is logged in with access to Add business partner and vendor
    When  add customer with valid payload
    Then  call add customer api
    And isApiHandled is verified as "<isApiHandled>" to add Customer
    And isRequestSuccess is verified as "<isRequestSuccess>" to add cutsomer
    And statusCode is verified as <statusCode> to test add customer
    And  message is verified "<message>" to test add customer


    Examples:
      |isApiHandled|isRequestSuccess|statusCode|message|
      |     TRUE   |  TRUE          |  200     |  Success |


  @AddBusinesspartner
  Scenario Outline: Verify AddBusinessPartner all with valid payload
    Given a user is logged in with access to Add business partner and vendor
    When  add vendor with valid payload
    Then  call add customer api
    And isApiHandled is verified as "<isApiHandled>" to add Customer
    And isRequestSuccess is verified as "<isRequestSuccess>" to add cutsomer
    And statusCode is verified as <statusCode> to test add customer
    And  message is verified "<message>" to test add customer


    Examples:
      |isApiHandled|isRequestSuccess|statusCode|message|
      |     TRUE       |         TRUE       |  200     |  Success |






