@RHTP_Feature
Feature: Home Screen Validation

  @RHTP_Request_Access
  Scenario: Verify Request Access functionality
    Given I navigate to MAC Suite RHTP Application in "QA" environment
    When I navigate to the Request Access page
    Then I validate all the mandatory fields on the Request Access page

  @RHTP_Home
  Scenario: Verify home screen elements
    Given I kill the previous browser session and launch new browser instance
    Given I navigate to MAC Suite RHTP Application in "QA" environment
    When I login to RHTP application as "RHTP" user
    Then I should see the RHTP home screen with all expected elements

  @RHTP_CA_Home @RHTP_CA_Communities
  Scenario: Verify CA home screen chatter functionality
    Given I kill the previous browser session and launch new browser instance
    Given I navigate to MAC Suite RHTP Application in "QA" environment
    When I login to RHTP application as "RHTP_CA" user
    Then I can navigate to RHTP connected home screen
    Then I should see the CMS Internal and Community Resource sections
    Then I can navigate to My Communities under home page
    Then I can update Chatter and verify the update was shared
    Then I can add a comment in Chatter and verify the comment was shared

  @RHTP_CA_Communities
  Scenario: Verify CA communities functionality
    # Given I navigate to MAC Suite RHTP Application in "QA" environment
    #   When I login to RHTP application as "RHTP_CA" user
    #   Then I can navigate to RHTP connected home screen
    When I navigate to Communities Tab
    Then I can navigate to My Communities under Communities page
    Then I can update Chatter in Communities Tab and verify the update was shared
    Then I can add a comment in Chatter in Communities Tab and verify the comment was shared

  @RHTP_CA_Resource_Library
  Scenario: Verify CA resource library functionality
    # Given I navigate to MAC Suite RHTP Application in "QA" environment
    # When I login to RHTP application as "RHTP_CA" user
    # Then I can navigate to RHTP connected home screen
    When I navigate to Resource Library Tab
    Then I can upload a file in Resource Library
    Then I can delete the uploaded file in Resource Library

  @RHTP_CA_Calendar
  Scenario: Verify CA calendar functionality
   # Given I navigate to MAC Suite RHTP Application in "QA" environment
   # When I login to RHTP application as "RHTP_CA" user
   # Then I can navigate to RHTP connected home screen
    When I can navigate to Calendar Tab
    Then I can validate event representation description