Feature: Validating Place APIs
  @AddPlace @Regression
  Scenario Outline: Verify if place is successfully added using Add Place API
    Given Add Place Payload with "<name>" "<language>" "<address>"
    When User calls "AddPlaceAPI" with "POST" HTTP request
    Then The API call is successful with a status code of 200
    And The "status" in the response body is "OK"
    And The "scope" in the response body is "APP"
    And verify placeId created maps to "<name>" using "GetPlaceAPI"

    # The last two 'And' can share the same step in the Step Definition file

  Examples:
    | name         | language | address                  |
    | Rakuba Home  | English  | 338 Minnaar Street, West |
#    | Waffle House | English  | 12 CLark Street, Reitz   |
    @DeletePlace @Regression
    Scenario: Verify if Delete place functionality is working
      Given DeletePlace Payload
      When User calls "DeletePlaceAPI" with "POST" HTTP request
      Then The API call is successful with a status code of 200
      And The "status" in the response body is "OK"

