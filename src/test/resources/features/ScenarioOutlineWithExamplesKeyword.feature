@Retest @Regressiontest
Feature: Verify the title for multiple words
Scenario Outline: Verify the title for multiple words
Given the Chrome browser is launched
And the browser window is maximized
 And the user navigates to "https://www.google.co.in"
 Then wait for 10 seconds
And search with "<word>" and click on enter key
Then page title contains "<word>"
Then quit the site

Examples:
|word|
|Sonia Gandhi|
|Rahul Gandhi|
|Ratan Tata|
|Kalam|
