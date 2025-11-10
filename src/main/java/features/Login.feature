Feature: Login functionality of Leaftaps application



Scenario: Login function with valid credentials

And Enter the username as 'standard_user'
And Enter the password as 'secret_sauce'
When Click on Login button
Then It should be logged in

Scenario: Login with invalid credentials

And Enter the username as 'std'
And Enter the password as 'sec'
When Click on Login button
But It should error message