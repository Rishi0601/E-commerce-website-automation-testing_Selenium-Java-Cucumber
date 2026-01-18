package stepdefinitions;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Electronicspage;
import pages.FillFormpage;
import pages.FurnitureResultspage;
import pages.Homepage;
import pages.LEDLightspage;
import pages.SpicesResultpage;
import pages.WiresResultpage;

public class SearchFunctionalitySteps {

    ExtentTest test;
    LEDLightspage led=new LEDLightspage();
    FillFormpage form=new FillFormpage();
    Homepage home=new Homepage();
    WiresResultpage wires=new WiresResultpage();
    FurnitureResultspage furnitures=new FurnitureResultspage();
    Electronicspage electronics=new Electronicspage();
    SpicesResultpage spice=new SpicesResultpage();

    //led
    @When("the user searches the {string} and {string} in the searchbox and press search button")
    public void the_user_searches_the_and_in_the_searchbox_and_press_search_button(String string, String string2) {
        test=Hooks.report.createTest("Testcase for searching keyword in the search box TC6");
        home.searchLEDLights(test,string,string2);
    }

    @Then("the user validates the {string} and {string} in the results page")
    public void the_user_validates_the_and_in_the_results_page(String string, String string2) {
        test=Hooks.report.createTest("Testcase for validating the keyword after search TC6");
        led.verifyLEDLightsKeyword(test, string, string2);
    }

    @Then("the user clicks on the More button and selects LED Strip Light from the list of items")
    public void the_user_clicks_on_the_more_button_and_selects_led_strip_light_from_the_list_of_items() {
        test=Hooks.report.createTest("Testcase for navigation to More and Strip Light TC6");
        led.clickOnMoreAndStripLight(test);
    }

    @Then("the user clicks on the Contact Now button on the results page")
    public void the_user_clicks_on_the_contact_now_button_on_the_results_page() {
        test=Hooks.report.createTest("Testcase for verifying Contact Now in results page TC6");
        led.verifyContactNow(test);
    }

    @Then("the user views the content form is opened and fills the content {string} and {string} and email {string} and {string} from the Excel and clicks submit")
    public void the_user_views_the_content_form_is_opened_and_fills_the_content_and_and_email_and_from_the_excel_and_clicks_submit(String string, String string2, String string3, String string4) {
        test=Hooks.report.createTest("Testcase for filling content form TC6");
        form.contentFill(test,string,string2,string3,string4);
    }

    @Then("the user user fills the form with name {string} and {string}, company name {string} and {string}, phone number {string} and {string}, and website {string} and {string} and presses submit")
    public void the_user_user_fills_the_form_with_name_and_company_name_and_phone_number_and_and_website_and_and_presses_submit(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8) {
        test=Hooks.report.createTest("Testcase for filling details form TC6");
        form.fillForm(test,string,string2,string3,string4,string5,string6,string7,string8);
    }

    @Then("the user validates successful registration using {string}> and {string} in Excel")
    public void the_user_validates_successful_registration_using_and_in_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase for successful registartion TC6");
        form.verifySuccessMessage(test, string, string2);
    }

    @When("the user navigate to the homepage using site logo")
    public void the_user_navigate_to_the_homepage_using_site_logo() {
        test=Hooks.report.createTest("Testcase for successful navigation to homepage TC6");
        form.gotoHomepage(test);
    }

    //wires
    @When("user enters wires keyword and clicks on search and enters {string} {string} from excel")
    public void user_enters_wires_keyword_and_clicks_on_search_and_enters_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for entering wires tc4");
        home.searchingWires(test, row, col);
    
    }

    @Then("user verifies wires search results and validates from {string} {string} from excel")
    public void user_verifies_wires_search_results_and_validates_from_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for wires search results tc4");
        wires.verifywires(test, row, col);
    }

    @Then("user clicks on pagination")
    public void user_clicks_on_pagination() {
        test= Hooks.report.createTest("Testcase for pagination click tc4");
        wires.clickingPagination(test);
    
    }

    @Then("user verifies pagination and validates from {string} {string} from excel")
    public void user_verifies_pagination_and_validates_from_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for pagination verification tc4");
        wires.verifyPagination(test, row, col);
    
    }

    @Then("clicks on firstpage and validates from {string} {string} {string} {string} from excel")
    public void clicks_on_firstpage_and_validates_from_from_excel(String row, String col, String row1, String col1) {
        test= Hooks.report.createTest("Testcase for firstpage tc4");
        wires.clickingFirstProduct(test, row, col, row1, col1);
    }

    //furniture
    @When("user enters furniture keyword and clicks on search  and enters {string} {string} from excel")
    public void user_enters_furniture_keyword_and_clicks_on_search_and_enters_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for enter furniture keyword tc4");
        furnitures.searchAndValidateResults(test, row, col);
    }
    @Then("user verfies living room   and validates from {string} {string} from excel")
    public void user_verfies_living_room_and_validates_from_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase to verify living room tc4");
        furnitures.verifyLivingRoomFurniture(test,row, col);
    }
    @Then("user resets searchbar")
    public void user_resets_searchbar() {
        test= Hooks.report.createTest("Testcase for reseting searchbar tc4");
        furnitures.resetsearchbar(test);
    }

    //electronics
    @When("the user verifies Made in China logo")
    public void the_user_verifies_made_in_china_logo() {
        test=Hooks.report.createTest("Testcase to verify Made In China logo in persent or not TC1");
        home.verifyWebsiteLogo(test);
    }

    @When("the user enters the keyword from {string} and {string} in Excel and clicks on search button")
    public void the_user_enters_the_keyword_from_and_in_excel_and_clicks_on_search_button(String string, String string2) {
        test=Hooks.report.createTest("Testcase to search the electronics keyword TC1");
        home.searchElectronics(test,string,string2);
    }

    @Then("the user verifies the keyword in the search results from {string} and {string} in Excel")
    public void the_user_verifies_the_keyword_in_the_search_results_from_and_in_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase to verify the search results after searching electronics TC1");
        electronics.verifyElectronicsLabel(test, string, string2);
    }

    @Then("the user clicks on Supplier Module List and selects Consumer Electronics from the Category")
    public void the_user_clicks_on_supplier_module_list_and_selects_consumer_electronics_from_the_category() {
        test=Hooks.report.createTest("Testcase for choosing correct filters TC1");
        electronics.chooseFilters(test);
    }

    @Then("the user validates the correct products are displayed by read value from {string} and {string} in Excel")
    public void the_user_validates_the_correct_products_are_displayed_by_read_value_from_and_in_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase for choosing correct filters TC1");
        electronics.verifyConsumerElectronics(test,string,string2);
    }

    @Then("the user clicks on ISO9000 validates the results by read value from {string} and {string} in Excel")
    public void the_user_clicks_on_iso9000_validates_the_results_by_read_value_from_and_in_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase for validating the ISO9000 filter choosen correctly");
        electronics.verifyISO(test,string,string2);
    }
    
    @Then("the user clicks on Diamond member checkbox verifies it")
    public void the_user_clicks_on_diamond_member_checkbox_verifies_it() {
        test=Hooks.report.createTest("Testcase for validating the check is happening on Diamond Member checkbox TC1");
        electronics.verifyDiamondMemberCheckbox(test);
    }

    //spices
    @When("user searche the {string} and {string} in searchbox and press search button")
    public void user_searche_the_and_in_searchbox_and_press_search_button(String string, String string2) {
        test=Hooks.report.createTest("Testcase for searching Spices in the searchbox");
        home.searchSpices(test, string, string2);
    }

    @Then("user click on first item its navigates to products details page and verifies the products page title match with Product name")
    public void user_click_on_first_item_its_navigates_to_products_details_page_and_verifies_the_products_page_title_match_with_product_name() {
        test=Hooks.report.createTest("Testcase for verifying Spices in results page after searching it");
        spice.verifyProductName(test);
    }

    @Then("user click on the contact now button")
    public void user_click_on_the_contact_now_button() {
        test=Hooks.report.createTest("Testcase for checking the contact now button");
        spice.clickContactnow(test);
    }

    @Then("the user views the content form and fills the content {string} and {string} and email {string} and {string} from the Excel and clicks submit")
    public void the_user_views_the_content_form_and_fills_the_content_and_and_email_and_from_the_excel_and_clicks_submit(String string, String string2, String string3, String string4) {
        test=Hooks.report.createTest("Testcase to fill content form in Spices' first product");
        form.contentFill(test, string, string2, string3, string4);
    }

    @Then("the user user fills the form with name {string} and {string}, company name {string} and {string}, phone number {string} and {string}, and website {string} and {string} and submits the form")
    public void the_user_user_fills_the_form_with_name_and_company_name_and_phone_number_and_and_website_and_and_submits_the_form(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8) {
        test=Hooks.report.createTest("Testcase to fill registration form in Spices' first product");
        form.fillForm(test, string, string2, string3, string4, string5, string6, string7, string8);
    }

    @Then("the user verifies successful registration using {string}> and {string} in Excel")
    public void the_user_verifies_successful_registration_using_and_in_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase to verify succesful registration in Spices' first product");
        form.verifySuccessMessage(test, string, string2);
    }
}
