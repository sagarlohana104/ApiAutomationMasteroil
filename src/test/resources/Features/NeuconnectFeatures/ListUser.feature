Feature: All test cases are list user related endpoint

  @ListUser
  Scenario Outline: Verify list all user with valid payload
    Given A user has logged in access with list user
    When List user api called
    And isApiHandled is verified as "<isApiHandled>" to test ListUser
    And isRequestSuccess is verified as "<isRequestSuccess>" to test listUser
    And statusCode is verified as <statusCode> to test list user
    And message is verified "<message>" to test list user

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200        | Success |




  @ListUser
  Scenario Outline: Verify ListUser without permission (valid token but no access)
    Given a user is logged in without access to list user api
    When List user api called
    And isApiHandled is verified as "<isApiHandled>" to test ListUser
    And isRequestSuccess is verified as "<isRequestSuccess>" to test listUser
    And statusCode is verified as <statusCode> to test list user
    And message is verified "<message>" to test list user

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | FALSE            | 403        | User is not authorized to access this resource: /ZCAPI/IUserManagementFeature/ListUsers |


  @ListUser
  Scenario Outline: Verify ListUser with invalid or expired token
    Given a user is logged in with invalid token to test list user
    When List user api called
    And isApiHandled is verified as "<isApiHandled>" to test ListUser
    And isRequestSuccess is verified as "<isRequestSuccess>" to test listUser
    And statusCode is verified as <statusCode> to test list user
    And message is verified "<message>" to test list user

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | FALSE            | 401        | Invalid jwt or token is expired |