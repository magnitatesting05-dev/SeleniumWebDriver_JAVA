@smoketest
Feature: Send Email from one account to another account


Scenario: send mail
Given the Chrome browser is launched
And the browser window is maximized
And I navigate to  the url "https://www.gmail.com"
And enter the username as "magnitatesting05@gmail.com" as username in username text field.
Then click on Next.
And enter the password as "Behappy@123" as password in password text field.
Then click on Next button.
Then wait for 25 seconds
When click on compose and Enter To, subject, Message body and click on send button
|To|subject|Message body|
|pavanialampalli83@gmail.com|Bday Wishes|Many more happy returns of the day|
|ravialampalli@gmail.com|Wishes|How are you?|
|jhansivedurada@gmail.com|Wishes |Good Morning!|
Then click on profileicon
Then click on signout


 