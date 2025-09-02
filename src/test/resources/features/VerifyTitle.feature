@smoketest @uat @Retest
Feature: Verify page Title after search

  Scenario: Verify the page title after searching a keyword
    Given the Chrome browser is launched
    And the browser window is maximized
    And the user navigates to "https://www.google.co.in"
    Then wait for 10 seconds
    And the user enters "Ratan Tata" in the search bar and presses the Enter key
    Then wait for 5 seconds
    And verify that the page title contains "Ratan Tata"