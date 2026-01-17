Feature: Validate Place API
@AddPlace
 Scenario Outline: Verify that a place is successfully added using AddPlaceAPI
    Given Add Place payload with  "<address>" "<language>" "<name>"
    When the user calls "AddPlaceAPI" with a "POST" HTTP request
    Then the API call is successful with status code 200
    And the "status" in the response body is "OK"
    And the "scope" in the response body is "APP"
    And verify place_Id created map to "<name>" using "GetPlaceAPI"
  
  Examples:
  | name    | language | address  |
  | AAhouse | English  | New York |
 @DeletePlace
 Scenario: Verify if Delete Place functionality is working
  Given DeletePlace Payload
  When the user calls "DeletePlaceAPI" with a "DELETE" HTTP request
  Then the API call is successful with status code 200
  And the "status" in the response body is "OK"
 