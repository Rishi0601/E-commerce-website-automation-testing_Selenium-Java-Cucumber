Feature: to check search functionality

@test6
Scenario Outline: To verify the keyword in the results based on certain filters
When the user searches the "<row0>" and "<col0>" in the searchbox and press search button
Then the user validates the "<row0>" and "<col0>" in the results page 
And the user clicks on the More button and selects LED Strip Light from the list of items
And the user clicks on the Contact Now button on the results page 
And the user views the content form is opened and fills the content "<row2>" and "<col2>" and email "<row3>" and "<col3>" from the Excel and clicks submit
And the user user fills the form with name "<row4>" and "<col4>", company name "<row5>" and "<col5>", phone number "<row6>" and "<col6>", and website "<row7>" and "<col7>" and presses submit
And the user validates successful registration using "<row8"> and "<col8>" in Excel

Examples:
|row0|col0|row1|col1|row2|col2|row3|col3|row4|col4|row5|col5|row6|col6|row7|col7|row8|col8|
|5|0|5|1|5|2|5|3|5|4|5|5|5|6|5|7|5|9|

@test1
Scenario Outline: To verify the electronics after searching
When the user verifies Made in China logo
And the user enters the keyword from "<row>" and "<col>" in Excel and clicks on search button
Then the user verifies the keyword in the search results from "<row>" and "<col>" in Excel
And the user clicks on Supplier Module List and selects Consumer Electronics from the Category
And the user validates the correct products are displayed by read value from "<row1>" and "<col1>" in Excel
And the user clicks on ISO9000 validates the results by read value from "<row2>" and "<col2>" in Excel
And the user clicks on Diamond member checkbox verifies it

Examples:
|row|col|row1|col1|row2|col2|
|0|0|0|1|0|2|

@test4
Scenario Outline: User searches for a keyword and verifies the search results
When user enters wires keyword and clicks on search and enters "<row0>" "<col0>" from excel
Then user verifies wires search results and validates from "<row1>" "<col1>" from excel
Then user clicks on pagination 
Then user verifies pagination and validates from "<row2>" "<col2>" from excel
Then clicks on firstpage and validates from "<row3>" "<col3>" "<row4>" "<col4>" from excel
    
Examples:
|row0|col0|row1|col1|row2|col2|row3|col3|row4|col4|
|3|2|3|2|3|0|3|5|3|6|
 
@test4
Scenario Outline: User searches furniture and verifies the search results
When user enters furniture keyword and clicks on search  and enters "<row5>" "<col5>" from excel
Then user verfies living room   and validates from "<row6>" "<col6>" from excel
Then user resets searchbar 

Examples:
|row5|col5|row6|col6|
|3|3|3|1|

Scenario Outline: To Search Spices and Perform functionality

When user searche the "<row0>" and "<col0>" in searchbox and press search button
Then user click on first item its navigates to products details page and verifies the products page title match with Product name
And user click on the contact now button
And the user clicks on the Contact Now button on the results page 
And the user views the content form and fills the content "<row1>" and "<col1>" and email "<row2>" and "<col2>" from the Excel and clicks submit
And the user user fills the form with name "<row3>" and "<col3>", company name "<row4>" and "<col4>", phone number "<row5>" and "<col5>", and website "<row6>" and "<col6>" and submits the form
And the user verifies successful registration using "<row7"> and "<col7>" in Excel

Examples:
|row0|col0|row1|col1|row2|col2|row3|col3|row4|col4|row5|col5|row6|col6|row7|col7|
|2|0|5|2|5|3|5|4|5|5|5|6|5|7|5|9|
