Feature: Login
Scenario:Facebook login
Given launch the chrome browser.
Then maximize the window.
Then Enter the url "https://www.facebook.com" in browser window.
Then wait for 10 seconds.
Then enter "students.magnitia@gmail.com" as email address in email field.
Then enter "Testing1512" as password in password field.
Then click on Login button.