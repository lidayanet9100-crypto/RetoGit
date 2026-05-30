Feature: User services with Excel

  @User
  Scenario: Manage user using Excel data

    Given I load user data from excel

    When I create the user using excel data
    Then I validate the response code 200

    When I get the user using excel data
    Then I validate the response code 200

    When I update the user using excel data
    Then I validate the response code 200