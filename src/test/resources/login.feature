Feature: validating the Login 
@first
Scenario: Register the account
Given Launch the url
When Enter the Firstname "Keerthi"  and Lastname "K" and email "keerthi@gmail.com"
And  Enter the password "Keerthi@2000"
And Click Continue button
Then  Validate that successfully registered the account

@second
Scenario: Login the account
Given Launch the url
When Enter the Firstname "Keerthi"  and Lastname "K" and email "keerthi@gmail.com"
And  Enter the password "Keerthi@2000"
And Click Continue button
Then  Validate that successfully registered the account


