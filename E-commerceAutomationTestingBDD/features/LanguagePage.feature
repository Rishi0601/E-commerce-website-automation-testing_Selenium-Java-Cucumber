Feature: To check the language dropdown is working with other languages

Scenario Outline: To check and verify different elements on the page and to check the behaviour of the page after changing languages

When the user clicks on Sign In on the homepage
Then from the language hover dropdown the user selects Español and verifies the page language and validate from "<row3>" and "<col3>" from Excel
Then from the language hover dropdown the user selects Français and verifies the page language and validate from "<row4>" and "<col4>" from Excel
Then from the language hover dropdown the user selects Deutsch and verifies the page language and validate from "<row5>" and "<col5>" from Excel
Then from the language hover dropdown the user selects Русский язык and verifies the page language and validate from "<row6>" and "<col6>" from Excel
Then from the language hover dropdown the user selects 日本語 and verifies the page language and validate from "<row7>" and "<col7>" from Excel
Then from the language hover dropdown the user selects English and verifies the page language and validate from "<row8>" and "<col8>" from Excel

Examples:
|row3|col3|row4|col4|row5|col5|row6|col6|row7|col7|row8|col8|
|4|2|4|3|4|4|4|5|4|6|4|7|