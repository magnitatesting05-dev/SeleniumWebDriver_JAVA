Feature: Verify page Title after search

  Scenario: Verify the page title after searching a keyword
    Given the Chrome browser is launched
    And the browser window is maximized
    And the user navigates to "https://www.google.co.in"
    Then wait for 10 seconds
    And the user enters <word> in the search bar and presses the Enter key and verify the page title should contains the same word or not
    |word|
    |Sonia Gandhi|
    |Rahul Gandhi|
    |Ratan Tata|
    |Gold Rate|
    
    