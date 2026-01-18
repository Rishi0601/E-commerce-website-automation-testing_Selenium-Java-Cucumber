
Feature: User Registration and Login on Made-in-China website

@test2
Scenario Outline: User login with invalid credentials
When user is able to verify signIn or Join Button validates from "<row1>" "<col1>" from excel
Then the user verifies Create Account page in new page and validate from "<row12>" and "<col12>" from Excel
Then user is able verify sigin page and validates from "<row2>" "<col2>" from excel
Then user should find Email box 
Then user is able to verify Verification code and validates from "<row3>" "<col3>" "<row4>" "<col4>"  from excel
Then user is able to signin with invalid credentials and validates from "<row5>" "<col5>" "<row6>" "<col6>" "<row7>" "<col7>" from excel
Then user clicks on forget password and validates from "<row11>" "<col11>" from excel

Examples:
|row1|col1|row2|col2|row3|col3|row4|col4|row5|col5|row6|col6|row7|col7|row11|col11|row12|col12|
|1|8|1|10|1|0|1|9|1|0|1|2|1|4|1|3|4|0|

@test2
Scenario Outline: User login with valid credentials
When user is able to verify signIn or Join Button validates from "<row1>" "<col1>" from excel
Then the user verifies Create Account page in new page and validate from "<row12>" and "<col12>" from Excel
Then user is able verify sigin page and validates from "<row2>" "<col2>" from excel
Then user should find Email box 
When user is able to verify Verification code and validates from "<row3>" "<col3>" "<row4>" "<col4>"  from excel
Then user is able to signin with  valid credentials and validates from "<row8>" "<col8>" "<row9>" "<col9>" "<row10>" "<col10>" from excel

Examples:
|row1|col1|row2|col2|row3|col3|row4|col4|row8|col8|row9|col9|row10|col10|row12|col12|
|1|8|1|10|1|0|1|9|1|5|1|6|1|7|4|0|








