#comments

Feature:Login Validation
@Smoke
Scenario: Login with valid cred
Given User tries to launch the  browser
When User tries to put the url 
Then Validate whether the application is launched properly 
And USer tries to pass the valid username
And User tries to pass the valid password
Then User tries to click the login button
And Validate whether user is succesffuly logged in 
And Close all the browser 

@Regression
Scenario: Login with invalid cred
Given  User tries to launch the browser
 When User tries to put the url 
Then Validate whether the application is launched properly 
And   USer tries to pass the invalid username
And   User tries to pass the invalid password
Then User tries to click the login button
And Validate whether user is not succesffuly logged in  to home screen
And Validate error msg is displayed 
And Close all the browser

@DifUsernamePassword
Scenario Outline:Login test with different usename and password
Given User tries to launch the  browser
When User tries to put the url 
Then Validate whether the application is launched properly 
And USer tries to pass the valid "<Username>" in username field
And User tries to pass the valid  "<Passsword >" in password field
Then User tries to click the login button
And Validate whether user is succesffuly logged in 
And Close all the browser

Examples:
|Username | Passsword |
|standard_user|secret_sauce|
|locked_out_user|secret_sauce|
|performance_glitch_user|secret_sauce|

@LogoPresent
Scenario:logo presence or on OrangeHRM home  Page
 Given I launch chrome browser
 When Open oranger hrm homepage
 Then  varify  that logo present on page
 And close browser

