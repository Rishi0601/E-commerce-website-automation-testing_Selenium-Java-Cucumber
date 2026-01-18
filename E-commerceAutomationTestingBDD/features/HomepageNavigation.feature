Feature: to perform operations on Categories in homepage

Scenario Outline: To verify the navigation of LED Tube under Categories in homepage
When the user navigate to the homepage using site logo
Then the user hovers over the Lights and Lighting and LED Tube under Categories
And the user verifies the keyword "<row>" and "<col>" on the next page and click on LED Light Tube filter

Examples:
|row|col|
|5|11|

@test99
Scenario: To verify few categories in categories section and verify the keyword in each page 

When user moves to categories section click on Manufacturing & Processing Machinery, verify the keyword Manufacturing & Processing Machinery is present on page
When user moves to categories section click on Consumer Electronics, verify the keyword Consumer Electronics is present on page
When user moves to categories section click on Industrial Equipment & Components, verify the keyword Industrial Equipment & Components is present on page
When user moves to categories section click on Electrical & Electronics, verify the keyword Electrical & Electronics is present on page
When user moves to categories section click on Construction & Decoration, verify the keyword Construction & Decoration is present on page
When user moves to categories section click on Light Industry & Daily Use, verify the keyword Light Industry & Daily Use is present on page
When user moves to categories section click on Auto, Motorcycle Parts & Accessories, verify the keyword Auto, Motorcycle Parts & Accessories is present on page
When user moves to categories section click on Apparel & Accessories, verify the keyword Apparel & Accessories is present on page
When user moves to categories section click on Lights & Lighting, verify the keyword Lights & Lighting is present on page
When user moves to categories section click on Sporting Goods & Recreation, verify the keyword Sporting Goods & Recreation is present on 
