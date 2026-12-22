Feature:RouteIQ Driver Management

Background:
Given user is on the RouteIQ login page
When  user enters vaild organization code, work email and password
And user clicks the Sign-in button
Then hub selection page should be displayed 
When user selects the hub "Bhiwandi central hub"
And user clicks on Launch operations Dashboard button
Then operations dashboard page should be displayed 
When user opens the Driver Management page
Then drivers page should be displayed 

@driver @export
Scenario: Export drivers as CSV
When user clicks the Export CSV button
Then a CSV file should be downloaded

@driver @import
Scenario: Import drrivers from CSV
When user imports the drivers CSV file "src/test/resources/testdata/drivers_import.csv"
Then drivers import success message should be shown

@driver @adddriver
Scenario: Add Driver button opens the form
When user clicks the Add Driver button
Then add driver form should be displayed 


@driver @positive
Scenario Outline: Add driver with other vaild values
When user clicks the Sign-in button
Then add driver form should be displayed
When user enters driver details with "<field>" as "<value>"
And user clicks the Sign-in button
Then add driver form should be closed

Examples:
|field    | value        |
|name     | Rahul kumar  |
|corridor |  pune        |
|shift    | Night Shift  |

@driver @negative @blank
Scenario Outline: Blank field shows the required message
When user clicks the Add Driver button
Then add driver form should be displayed
When user enters driver details with "<field>" as ""
And user clicks the submit driver button
Then driver form message "<message>" should be shown


Examples:
|field          |  message
|name           | please fill out this field.        |
|dob            | please fill out this field.        |
|aadhaar        | please fill out this field.        |
|licence        |please fill out this field.         |
|expiry         | please fill out this field.        |
|terminal       |please select an item in the list.  |
|corridor       | please select an item in the list. |


@driver @negative @invaild
Scenario Outline:Driver is not added when <field> is "<value>"
When  user clicks the Add Driver button
Then add driver form should be displayed 
When user enters driver details with "<field>" as "<value>"
Then driver sould not be added 

Examples:

|field     |value          |
|name      | 12345         |
|mobile    |               |
|mobile    | 12345         |
|emergency |               |
|emergency | 12345         |
|dob       | 01-01-2030    |
|aadhaar   |  1234         |
|licence   |  @@@          |
|expiry    |01-01-2020     |




@driver @cancel
Scenario: cancle the add driver form
When user clicks the Add Driver button
Then add driver form should be displayed 
When user clicks the cancel driver button
Then add driver form should be closed 




 