@bct-dsg-osg-readonly-access-user
Feature: BCT Contracts, CMCS Contracts and Contract Action permissions for dsg+osg read only access user

  @contract_creation_and_actions @regression @no-retry
  Scenario: BCT DSG+OSG read only access users can create and edit contracts
    Given I navigate to MAC Suite Application in "UAT" environment
    When I login as "BCT_DSG_OSG_READ" user
    And I open "CMCS Budget & Contract Tracker" app
    Then the "CMCS Budget & Contract Tracker" should be fully loaded
    When I click on "Contracts" menu
    ##### Use the below step to directly navigate to the Contract details page #####
    ####Then I click on the first record link in the "Record Number" column

    #============================================================================
    #TC_01: Verify Contracts Modal with Sections, Fields and record creation
    #============================================================================

    And I click New button
    And I fill the "Information" section with:
      | Component         | CMCS                                      |
      | Group             | DSG                                       |
      | Division Owner    | DBDA                                      |
      | Contract Status   | Expired                                   |
      | Project #         | ${random}                                 |
      | Product           | MACBIS Data Analytic                      |
      | Product Title     | Automated Test Contract Edit ${timestamp} |
      | P.O.P. Start Date | 11/12/2025                                |
      | P.O.P. End Date   | 12/30/2026                                |
    And I fill the "Contract Details" section with:
      | Contract Number        | AutoContract${timestamp} |
      | Order Number           | ORD-${timestamp}         |
      | Total Contract Amount  | 6000000                  |
      | Total Obligated Amount | 7000000                  |
      | Contract Type          | Firm Fixed Price         |
      | Award Type             | Delivery Order           |
    And I fill the "Contact Information" section with:
      | OAGM Division                   | ASG - DQC                                                         |
      | Contract Officer                | Pankaj Ghosh                                                      |
      | Contract Specialist             | Binu Chemmayath                                                   |
      | Contract Officer Representative | Gandhi Yenda                                                      |
      | Vendor                          | Pankaj_Test                                                       |
      | Vendor Point of Contact         | Shital Deshmukh                                                   |
      | Business Classification         | Socially and Economically Disadvantaged, Hub Zone                 |
      | Vendor Vehicle                  | Research, Measurement, Assessment, Design, and Analysis (RMADA) 2 |
    And I click the Save button
    Then I should see the success message

    # =========================================
    # TC_02: Verify Contract Details Page
    # =========================================

    And I should see the contract header shows:
      | Group           | DSG                  |
      | Division Owner  | DBDA                 |
      | Product         | MACBIS Data Analytic |
      | Contract Status | Expired              |
    And I should see the contract number and order number in the header

    #=====================================================================================================
    #TC_03: Make updates to the Fields under Contract Details page and verify Field History Tracking
    #=====================================================================================================

    When I edit the contract details
    And I update the "Information" section with:
      | Component            | Other                                     |
      | Other Component      | Test Other Component                      |
      | Group                | Other                                     |
      | Other Group          | Test Other Group                          |
      | Division Owner       | Other                                     |
      | Other Division Owner | Test Other Division Owner                 |
      | Contract Status      | Technical Evaluation Panel (TEP)          |
      | Project #            | ${random}                                 |
      | Product              | Other                                     |
      | Other Product        | Test Other Product                        |
      | Product Title        | Automated Test Contract Edit ${timestamp} |
      | P.O.P. Start Date    | 12/11/2026                                |
      | P.O.P. End Date      | 01/05/2027                                |
    And I click the Save button
    When I navigate to the "Field History Tracking" tab
    Then I should see field history for the following changes:
      | Created.             |
      | Record Number        |
      | Component            |
      | Other Component      |
      | Project #            |
      | Group                |
      | Other Group          |
      | Division Owner       |
      | Other Division Owner |
      | Contract Status      |
      | Product              |
      | Other Product        |
      | Product Title        |
      | P.O.P. Start Date    |
      | P.O.P. End Date      |
    When I navigate back to the record link
    And I update the "Contract Details" section with:
      | Contract Number        | AutoContract${timestamp} |
      | Order Number           | ORD-${timestamp}         |
      | Total Contract Amount  | 8000000                  |
      | Total Obligated Amount | 9000000                  |
      | Contract Type          | Other                    |
      | Other Contract Type    | Test Other Contract Type |
      | Award Type             | Other                    |
      | Other Award Type       | Test Other Award Type    |
    And I click the Save button
    When I navigate to the "Field History Tracking" tab
    Then I should see field history for the following changes:
      | Contract Number        |
      | Order Number           |
      | Total Contract Amount  |
      | Total Obligated Amount |
      | Contract Type          |
      | Other Contract Type    |
      | Award Type             |
      | Other Award Type       |
    When I navigate back to the record link
    And I update the "Contact Information" section with:
      | OAGM Division           | Other                                       |
      | Other OAGM Division     | Test Other OAGM Division                    |
      | Business Classification | Other Than Small                            |
      | Vendor Vehicle          | Full and Open/ No existing contract vehicle |
    And I update the following fields:
      | Contract Officier               | Yelena Buchynsky |
      | Contract Specialist             | Jada Garrett     |
      | Contract Officer Representative | Binu Chemmayath  |
      | Vendor                          | Test             |
      | Vendor Point of Contact         | A Deshmukh       |
    And I click the Save button
    When I navigate to the "Field History Tracking" tab
    Then I should see field history for the following changes:
      | OAGM Division                   |
      | Other OAGM Division             |
      | Contract Officer                |
      | Contract Specialist             |
      | Contract Officer Representative |
      | Vendor                          |
    When I navigate back to the record link

    # ==================================================
    # TC_04: Verify Notes section under Contracts tab.
    # ==================================================

    When I navigate to the "Notes" tab
    And I add a note with text "Add note test"
    Then I should see the note "Add note test" displayed
    When I edit the last note to "Edit note test"
    Then I should see the note "Edit note test" displayed
    Then I delete the last note
    Then I should see note deleted confirmation

    # =============================================================================
    # TC_05: Verify Create TEP Milestone Tasks functionality under Contracts page
    # =============================================================================

    When I click on "Create TEP Milestone Tasks" button
    Then I should see the "Create TEP Milestone Tasks" modal is displayed
    And I click on "Create Tasks" button

    #==================================================================================
    #TC_06: Verify Create Optional Milestone Tasks functionality under Contracts page
    #======================================================

    When I click on "Create Optional Milestone Tasks" button
    Then I should see the "Create Optional Milestone Tasks" modal is displayed
    And I should see the following tasks in the "Create Optional Milestone Tasks" modal:
      | TEP Vendor Clarification Questions to AQD                                                                                                                          |
      | Vendor Clarification Questions to Vendors                                                                                                                          |
      | Vendor Clarification Responses to AQD                                                                                                                              |
      | Technical Evaluations Completed                                                                                                                                    |
      | Cost/Price Analysis Completed                                                                                                                                      |
      | Discussions/Negotiations, If Necessary                                                                                                                             |
      | Final Quote Revisions Due, If Requested                                                                                                                            |
      | Final Evaluations, If Revisions Requested                                                                                                                          |
      | Source Selection Documentation Completed                                                                                                                           |
      | Contract Award and File Prepared                                                                                                                                   |
      | Contract Award and File Reviewed (Including Legal)                                                                                                                 |
      | Contract Awarded                                                                                                                                                   |
      | Request for Debriefings from Unsuccessful Offerors Due (3 days from notice)                                                                                        |
      | Protest Time Frame [FAR 33.103] (10 days after contract award or within 5 days after a debriefing date offered to the protestor under a timely debriefing request) |
    And I select the following tasks in the "Create Optional Milestone Tasks" modal:
      | TEP Vendor Clarification Questions to AQD                                                                                                                          |
      | Protest Time Frame [FAR 33.103] (10 days after contract award or within 5 days after a debriefing date offered to the protestor under a timely debriefing request) |
    And I click on "Create Tasks" button
    Then I navigate to the "Tasks" tab
    Then I click on "Create new..." button
    #### Then I should see field "Assigned To" with value "Pankaj UAT BCT DSG OSG cru Access User"
    And I fill the "Create Task" section with:
      | Subject  | Send Quote      |
      | Due Date | 11/30/2026      |
      | Name     | Shital Deshmukh |
    Then I click the Save button
    And I should see the success message
    And I click on "View More" button
    And I should see the following tasks are displayed in the "Tasks" tab:
      | TEP Vendor Clarification Questions to AQD                                                                                                                          |
      | Protest Time Frame [FAR 33.103] (10 days after contract award or within 5 days after a debriefing date offered to the protestor under a timely debriefing request) |
      | Send Quote                                                                                                                                                         |
    When I click on the hyperlink "Send Quote"
    Then I update the "Task Information" section with:
      | Subject  | Other                  |
      | Due Date | 10/30/2026             |
      | Name     | Binu Chemmayath        |
      | Comments | This is a test comment |
    And I update the "Additional Information" section with:
      | Priority | High      |
      | Status   | Completed |
    Then I click the Save button
    And I click on "Delete" button
    And I should see the "Delete Task" modal is displayed
    And I click on "Delete" button

    #======================================================
    #TC_07: Verify Create Contract Action Modal and fields
    #======================================================

    When I click on "Create Contract Action" button
    And I fill the "Create Contract Action" modal with:
      | Fiscal Year             | FY25          |
      | Contract Action         | MOD           |
      | Contract Action Type    | J&A Extension |
      | Contract Obligation     | 300000        |
      | P.O.P. Start Date       | 08/21/2025    |
      | P.O.P. End Date         | 02/09/2026    |
      | PAA/DER Submission Date | 10/11/2026    |
      | PAA Approval Date       | 12/21/2026    |
      | DER Approval Date       | 12/25/2026    |
    And I click the Save button
    When I open the contract actions menu
    Then I should see the contract actions menu is displayed
    Then I click on Contract Action Number under Contract Actions table

    #=======================================================================================================
    #TC_08: Make updates to the fields under Contract Action Details page and verify Field History Tracking
    #=======================================================================================================

    And I update the "Information" section with:
      | Fiscal Year                | FY26                       |
      | Contract Action            | Recompete                  |
      | Contract Action Type       | Other                      |
      | Other Contract Action Type | Test Other Contract Action |
      | Contract Obligation        | 400000                     |
      | P.O.P. Start Date          | 11/05/2026                 |
      | P.O.P. End Date            | 11/28/2026                 |
      | PAA/DER Submission Date    | 05/31/2027                 |
      | PAA Approval Date          | 09/30/2027                 |
      | DER Approval Date          | 11/30/2027                 |
    And I click the Save button
    When I navigate to the "Field History Tracking" tab
    Then I should see field history for the following changes:
      | Created.                   |
      | Contract Action Number     |
      | Fiscal Year                |
      | Contract Action Type       |
      | Other Contract Action Type |
      | Contract Obligation        |
      | P.O.P. Start Date          |
      | P.O.P. End Date            |
    When I navigate back to the record link

    #======================================================
    #TC_09: Verify Notes section under Contract Action page
    #=======================================================

    When I navigate to the "Notes" tab
    And I add a note with text "Add note test"
    Then I should see the note "Add note test" displayed
    When I edit the last note to "Edit note test"
    Then I should see the note "Edit note test" displayed
    Then I delete the last note
    Then I should see note deleted confirmation

  # ====================================================================
  # TC_10: Verify CMCS Contracts tab, list views and displayed buttons
  # ====================================================================

  @bct_readyonly_access_CMCSContractstab @regression @no-retry
  Scenario: BCT DSG+OSG read only access users have read only access under CMCS Contracts tab
    When I navigate to the "Home" page
    Then the "CMCS Contracts Dashboard" should be fully loaded
    And I click on "CMCS Contracts" menu
    And I should not see New button
    And Verify "All Contracts" list view is displayed
    Then I verify the "All Contracts" table columns are correct:
      | Contract / Order Number     |
      | Contract Title              |
      | Group Procurement Lead      |
      | Contract Type               |
      | CMCS Contract Record Number |
      | Contract Status             |
      | Component                   |

    #======================================================
    #TC_11: Verify "View Contract Actions" functionality CMCS Contracts tab
    #======================================================

    When I click on "View Contract Actions" button
    Then I verify "View CMCS Contracts" button is displayed
    And I click on "View CMCS Contracts" button
    And I click on "View Contract Actions" button
    And Verify "All Contract Action" list view is displayed
    And I click on the first record link in the "Contract / Order Number" column
    And I should not see Edit button
    And I should not see Create Contract Action button

    #===================================================================
    #TC_12: Verify "Contract Option Years" tab under CMCS Contract page
    #===================================================================

    When I navigate to the "Contract Option Years" tab
    And I verify the "Total Contract Action Amounts" section is displayed
    Then I should see the summary value "Total Anticipated Amount" is displayed
    And I should see the summary value "Total Obligated Amount" is displayed
    And I should see the "Contract Cost Details" table displayed
    Then I verify the "Contract Cost Details" table columns are correct:
      | Contract Action Number |
      | P.O.P. Start Date      |
      | P.O.P. End Date        |
      | Fiscal Year            |
      | Anticipated Amount     |
      | Obligated Amount       |
    #### When I click View All
    Then I sum the "Anticipated Amount" column in the "Contract Cost Details" table
    And match it with the "Total Anticipated Amount" displayed
    Then I sum the "Obligated Amount" column in the "Contract Cost Details" table
    And match it with the "Total Obligated Amount" displayed

    #===================================================================
    #TC_13: Verify Notes section under CMCS Contract page
    #===================================================================

    When I navigate to the "Notes" tab
    And I add a note with text "Add note test"
    Then I should see the note "Add note test" displayed
    When I edit the last note to "Edit note test"
    Then I should see the note "Edit note test" displayed
    Then I delete the last note
    Then I should see note deleted confirmation

    #===================================================================
    #TC_14: Verify CMCS Contract Field History Tracking
    #===================================================================

    When I navigate to the "Field History Tracking" tab
    Then I should see field history for the following changes:
      | Created.              |
      | CMCS Contracts Number |
