Feature: Validation of links under Product Directory on Made-in-China website

@test10
Scenario Outline: User navigates through various sections of the Product Directory
When the user hovers over the buyer module and clicks on Product Directory 
Then the user clicks on Machine Tools link and validates from "<row0>" "<col0>" from Excel
Then the user clicks on Engineering & Construction Machinery link and validates from "<row>1" "<col1>" from Excel
Then the user clicks on Woodworking Machinery link and validates from "<row2>" "<col2>" from Excel
Then the user clicks on Plastic Machinery link and validates from "<row3>" "<col3>" from Excel
Then the user clicks on Metallic Processing Machinery link and validates from "<row4>" "<col4>" from Excel
Then the user clicks on Mould link and validates from "<row5>" "<col5>" from Excel
Then the user clicks on Laser Equipment link and validates from "<row6>" "<col6>" from Excel
Then the user clicks on Casting & Forging link and validates from "<row7>" "<col7>" from Excel
Then the user  clicks on Agricultural Machinery link and validates from "<row8>" "<col8>" from Excel

Examples:
|row0|col0|row1|col1|row2|col2|row3|col3|row4|col4|row5|col5|row6|col6|row7|col7|row8|col8|
|9|0|9|1|9|2|9|3|9|4|9|5|9|6|9|7|9|8|

Scenario Outline: To perform hover and click on buyer and verify text

When hover on buyer click on New User Guide and verify "<row1>" "<col1>" from excel
Then user should verify the url contains text "<row4>" "<col4>" from excel and confirm the presence of title on page
And click on site logo to go back to homepage

When hover on buyer click on Audited Suppliers Reports and verify "<row2>" "<col2>" from excel
Then user should verify the url contains text "<row5>" "<col5>" from excel and check the title and relevent content on the page
And click on site logo to go back to homepage

When hover on buyer click on Meet Suppliers and verify "<row3>" "<col3>" from excel
Then user should verify the url contains text "<row6>" "<col6>" from excel and check the title and appropriate content on the page
And click on site logo to go back to homepage

Examples:
|row1|col1|row2|col2|row3|col3|row4|col4|row5|col5|row6|col6|
|6|0|6|1|6|2|6|3|6|4|6|5|

    
