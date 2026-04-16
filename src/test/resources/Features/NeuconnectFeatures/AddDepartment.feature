Feature: All test cases are add department related endpoint


  @AddDepartment
  Scenario Outline:Verify add all department  with valid payload
    Given A user has logged in access with add Department
    And Add dept with valid payload
    And Add dept api caled
    And dept list api called
    And isApiHandled is verified as "<isApiHandled>" to add Department
    And isRequestSuccess is verified as "<isRequestSuccess>" to add Department
    And statusCode is verified as <statusCode> to test add Department
    And message is verified "<message>" to test add Department


    Examples:
      |isApiHandled|isRequestSuccess|statusCode|message|
      |     TRUE       |         TRUE       |  201      |  Success |



  @AddDepartment
  Scenario Outline: Verify ListUser without permission (valid token but no access)
    Given a user is logged in with invalid token to test add department
    And isApiHandled is verified as "<isApiHandled>" to add Department
    And isRequestSuccess is verified as "<isRequestSuccess>" to add Department
    And statusCode is verified as <statusCode> to test add Department
    And message is verified "<message>" to test add Department

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | FALSE            | 403        | User is not authorized to access this resource: /ZCAPI/IUserManagementFeature/AddDepartment |


  @AddDepartment
  Scenario Outline: Verify ListUser with invalid or expired token
    Given a user is logged in without access to list add department
    And isApiHandled is verified as "<isApiHandled>" to add Department
    And isRequestSuccess is verified as "<isRequestSuccess>" to add Department
    And statusCode is verified as <statusCode> to test add Department
    And message is verified "<message>" to test add Department

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | FALSE            | 401        | Invalid jwt or token is expired |















