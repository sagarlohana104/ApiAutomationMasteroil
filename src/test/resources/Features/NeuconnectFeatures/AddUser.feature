Feature: All add user test cases related;



  @adduser
  Scenario Outline: Verify add user with valid payload
    Given A user has logged in access with add user
    And Extract department id from department list
    And  Add user with valid payload
    And Call add user api
    And Call user list api
    And isApiHandled is verified as "<isApiHandled>" to test addUser
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addUser
    And statusCode is verified as <statusCode> to test add user
    And message is verified "<message>" to test add user

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 201      | Success |




  @adduser
  Scenario Outline: Verify add user with duplicate email
    Given A user has logged in access with add user
    And Extract department id from department list
    And  Add user with duplicate email address
    And Call add user api
    And Call user list api
    And isApiHandled is verified as "<isApiHandled>" to test addUser
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addUser
    And statusCode is verified as <statusCode> to test add user
    And message is verified "<message>" to test add user

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | FALSE           | 409     | User with email 'sagartesting@gmail.com' already exists. |



  @adduser
  Scenario Outline: Verify add user with duplicate username
    Given A user has logged in access with add user
    And Extract department id from department list
    And  Add user with duplicate username
    And Call add user api
    And Call user list api
    And isApiHandled is verified as "<isApiHandled>" to test addUser
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addUser
    And statusCode is verified as <statusCode> to test add user
    And message is verified "<message>" to test add user

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | FALSE           | 409     | Username 'sagar' already exists. It must be unique. |





  @adduser
  Scenario Outline: Verify add user with invalid role
    Given A user has logged in access with add user
    And Extract department id from department list
    And  Add user with invalid role
    And Call add user api
    And Call user list api
    And isApiHandled is verified as "<isApiHandled>" to test addUser
    And isRequestSuccess is verified as "<isRequestSuccess>" to test addUser
    And statusCode is verified as <statusCode> to test add user
    And message is verified "<message>" to test add user

    Examples:
      | isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | FALSE           | 422     |[ \"fullaccess12\" ] not found, atleast one tag should be available|

