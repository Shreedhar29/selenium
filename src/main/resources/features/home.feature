Feature: Home Page Functionality
  Background:
    When User successfully logins with valid credentials

#
#  Scenario: Verify all the homepage components are visible
#    Given user is on the homepage
#    Then  the all the 7 widgets of dashboard should visible

  Scenario:   Add new employee from pim module
    Given user is on the dashboard
    When user navigates to pim module
    And user click on add employee
    And user enter employee details and saves the record
    Then employee added successfully message should display
#
#  Scenario: Search employee in PIM Module
#    Given User is in dashboard
#    When user navigates to pim module
#    And user enters the employee details
#    And user click on search button
#    Then matching employee details should be visible
#
#  Scenario:  Delete employee from pim module
#    Given User is in dashboard
#    When user navigate to pim module
#    And user enters the employee details
#    And user click on search button
#    Then matching employee details should be visible
#    When User clicks the Delete button for the employee
#    Then a delete confirmation popup should be displayed
#    When User confirms the deletion
#    Then the employee record should be deleted successfully
#
#
#
