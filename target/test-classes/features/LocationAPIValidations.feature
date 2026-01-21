Feature: Validation of Location API

  @P1 @AddLocation
  Scenario Outline: Verify the location is added successfully by using Post call in API
    Given Create api request with "<name>" "<phone_number>" "<address>" for adding a location
    When perform "addLocation" with "POST" call with query parameters
    Then Verify "status" as "OK"
    And Verify "scope" as "APP"

    Examples:
      | name  | phone_number | address   |
      | Mohan | 8309097506   | Bengaluru |

  @DeleteLocation
  Scenario: Verify location is deleted successfully
    Given provide DeletePlace payload
    When perform "deleteLocation" with "DELETE" call with query parameters
    Then Api response got success with status code 200
    And Verify "status" as "OK"
