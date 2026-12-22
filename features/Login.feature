Feature: RouteIQ Login and Operations Dashboard launch
As a RouteIQ user I want to log in with my organization credentials So that I can select my hub and open the operations dashboard

Background:
Given user is on the RouteIQ login page

@smoke @positive
Scenario: Valid user logs in, selects hub and launches Operations dashboard

When user enters valid organization code, work email and password
And user clicks the Sign-in button
Then hub selection page should be displayed
When user selects the hub "Bhiwandi central hub"
And user clicks on Launch Operations Dashboard button
Then operations dashboard page should be displayed
And selected hub "Bhiwandi central hub" should be shown on the dashboard


@negative @orgcode
Scenario: Blank organization code shows required field messages
When user enters organization code "", work email "testingteamkiaq@gmail.com" and password "Test@123456"
And user clicks the Sign-in button
Then "Please fill out this field." message should be shown
When user clicks outside the field
Then "Organization code is required" error should be shown

@negative @workemail
Scenario: Blank Work email shows required field messages
When user enters organization code "MAH-LOGIX", work email "" and password "Test@123456"
And user clicks the Sign-in button
Then "Please fill out this field." message should be shown
When user clicks outside the field
Then "is not allowed to be empty" error should be shown

@negative @password
Scenario: Blank password shows required field messages
When user enters organization code "MAH-LOGIX", work email "testingteamkiaq@gmail.com" and password ""
And user clicks the Sign-in button
Then "Please fill out this field." message should be shown
When user clicks outside the field
Then "is not allowed to be empty" error should be shown


@negative @blankfields
Scenario Outline: Blank mandatory field shows required message
When user enters organization code "<orgCode>", work email "<email>" and password "<password>"
And user clicks the Sign-in button
Then "Please fill out this field." message should be shown
When user clicks outside the field
Then "is not allowed to be empty" error should be shown

Examples:
|field             | orgCode   | email                     | password    | error                         |
|Organization code | MAH-LOGIX | testingteamkiaq@gmail.com | Test@123456 | Organization Code is required |
|Work email        | MAH-LOGIX |                           | Test@123456 | is not allowed to be empty    |
|Password          | MAH-LOGIX | testingteamkiaq@gmail.com |             | is not allowed to be empty    |
