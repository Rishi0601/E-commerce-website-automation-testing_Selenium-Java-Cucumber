Feature: Validation of footer links on Made-in-China Website

@test8
Scenario Outline: Verify redirections and page titles for various categories for footer links
Then the user clicks on the Furniture link and verifies Furniture page from "<row0>" "<col0>"  from Excel
Then the user clicks on the Apparel & Clothing  link and verifies  page from "<row1>" "<col1>"  from Excel
Then the user clicks on the Auto Parts & Accessories  link and verifies  page from "<row2>" "<col2>"  from Excel
Then the user clicks on the Bags, Cases & Luggages link and verifies  page from "<row3>" "<col3>"  from Excel
Then the user clicks on the Computer Products link and verifies  page from "<row4>" "<col4>"  from Excel
Then the user clicks on the Consumer Electronics link and verifies  page from "<row5>" "<col5>"  from Excel
Then the user clicks on the Electrical Equipment link and verifies  page from "<row6>" "<col6>"  from Excel
Then the user clicks on the Electronic Components link and verifies  page from "<row7>" "<col7>"  from Excel
Then the user clicks on the Gifts, Crafts & Collectibles link and verifies  page from "<row8>" "<col8>"  from Excel
Then the user clicks on the Motorcycles & Scooters link and verifies  page from "<row9>" "<col9>"  from Excel
Then the user clicks on the Sealing, Packaging, Storage & Shelving link and verifies  page from "<row10>" "<col10>"  from Excel
Then the user clicks on the Building Materials & Supplies link and verifies  page from "<row11>" "<col11>"  from Excel

Examples:
|row0|col0|row1|col1|row2|col2|row3|col3|row4|col4|row5|col5|row6|col6|row7|col7|row8|col8|row9|col9|row10|col10|row11|col11|
|7|0|7|1|7|2|7|3|7|4|7|5|7|6|7|7|7|8|7|9|7|10|7|11|
      
      
