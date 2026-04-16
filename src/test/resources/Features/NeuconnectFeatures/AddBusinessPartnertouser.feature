Feature: all cases are related to the addbusinesspartnerto user



  @AddBusinessToUsertoUser
  Scenario Outline: Verify the list business partner to user
    Given A user has logged in access with addBusinessPartnertouser
    When extract vendor code from the list all business type api
    And Extract user id from user list
    And Call addbusinesspartnertouser api
    And isApiHandled is verified as "<isApiHandled>" to addBusinessPartnertouser
    And isRequestSuccess is verified as "<isRequestSuccess>" to addBusinessPartnertouser
    And statusCode is verified as <statusCode> to test addBusinessPartnertouser
    And message is verified "<message>" to addBusinessPartnertouser

    Examples:
      |  isApiHandled | isRequestSuccess | statusCode | message |
      | TRUE         | TRUE             | 200        | Success |