Feature: All add province test cases related;

  @addProvince
  Scenario Outline: Verify add province with valid payload
    Given A user has logged in access with add province
    And Prepare add province payload with provinceName "Sindh"
    And Call add province api
    And Call province list api
    And isApiHandled is verified as "<isApiHandled>" to test addProvince
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addProvince
    And statusCode is verified as <statusCode> to test add province
    And message is verified "<message>" to test add province

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 201        | Success |