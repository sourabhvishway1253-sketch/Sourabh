Feature: Login to Vtiger Application

@SmokeTest
Scenario: Login to Vtiger Application with valid credentials
Given enter the url
When enter the username "admin" and password "admin"
Then click on login button
Then The home page should be displayed

@RegressionTest
Scenario: Login to Vtiger Application with invalid credentials
Given enter the url
When enter the username "admin" and password "manager"
Then click on login button
Then error message should be displayed

#Parameterization
@SanityTest
Scenario Outline: Login to Vtiger
  Given enter the url
  When enter the username <userName> and Password <password>
  Then click on login button
  Then Home page should be displayed

  Examples:
    | userName | password |
    | admin    | admin    |
    | manager  | admin    |
    | admin    | manager  |
    | admin    | admin    |

#Datatable
@RegTest
Scenario: Login to Vtiger Application with valid credentials
Given enter the url
When enter the username and password and click on login button
 | admin    | admin    |
Then Home page should be displayed

