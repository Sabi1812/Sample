Feature: verify the login module
Scenario: verify the login with valid credentials
Given User is on the Home page
When User enter username "Saabira096" and password "Sabi@1812" 
And User click login button
Then User verify the success message after login "Hello Saabira096!"

Scenario: verify the login with invalid credentials
Given User is on the Home page
When User enter username "Saabira" and password "Sabi@123" 
And User click login button
Then User verify the error message after clicking the login "Invalid Login details or Your Password might have expired."