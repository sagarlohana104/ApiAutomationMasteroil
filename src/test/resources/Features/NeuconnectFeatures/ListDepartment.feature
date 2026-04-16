Feature: All test cases are list department related endpoint


  @ListDepartment
  Scenario Outline:Verify list all department  with valid payload
    Given A user has logged in access with list Department
    When List Department api called
    And isApiHandled is verified as "<isApiHandled>" to test Department
    And isRequestSuccess is verified as "<isRequestSuccess>" to test Department
    And statusCode is verified as <statusCode> to test list Department
    And message is verified "<message>" to test update list Department


    Examples:
      |isApiHandled|isRequestSuccess|statusCode|message|
      |     TRUE       |         TRUE       |  200       |  Success |



  @ListDepartment
  Scenario Outline: Verify Department without api access
    Given a user is logged in with invalid token to test list Department
    When List Department api called
    And isApiHandled is verified as "<isApiHandled>" to test Department
    And isRequestSuccess is verified as "<isRequestSuccess>" to test Department
    And statusCode is verified as <statusCode> to test list Department
    And message is verified "<message>" to test update list Department


    Examples:
      | isApiHandled | isRequestSuccess | statusCode  | message           |
      | TRUE         | FALSE             | 403        | User is not authorized to access this resource: ZCAPI/IUserManagementFeature/ListDepartments|


  @ListDepartment
  Scenario Outline: Verify add Department with session expiration
    Given a user is logged in without access to list Department api
    When List Department api called
    And isApiHandled is verified as "<isApiHandled>" to test Department
    And isRequestSuccess is verified as "<isRequestSuccess>" to test Department
    And statusCode is verified as <statusCode> to test list Department
    And message is verified "<message>" to test update list Department


    Examples:
      | isApiHandled | isRequestSuccess | statusCode  | message           |
      | TRUE         | FALSE             | 401        | Invalid jwt or token is expired |













