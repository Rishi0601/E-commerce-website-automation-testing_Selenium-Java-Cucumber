package stepdefinitions;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Homepage;
import pages.LEDLightspage;

public class HomepageNavigationSteps {
    
    ExtentTest test;
    Homepage home=new Homepage();   
    LEDLightspage led=new LEDLightspage(); 

    @When("the user hovers over the Lights and Lighting and LED Tube under Categories")
    public void the_user_hovers_over_the_lights_and_lighting_and_led_tube_under_categories() {
        test=Hooks.report.createTest("Testcase for navigation to categories and select LED Tube TC6");
        home.navigationToLedTube(test);
    }

    @Then("the user verifies the keyword {string} and {string} on the next page and click on LED Light Tube filter")
    public void the_user_verifies_the_keyword_and_on_the_next_page_and_click_on_led_light_tube_filter(String string, String string2)  {
        test=Hooks.report.createTest("Testcase for verifying the LED Tube keyword in the results page TC6");
        led.verifyLEDLightTube(test, string, string2);
    }

    @When("user moves to categories section click on Manufacturing & Processing Machinery, verify the keyword Manufacturing & Processing Machinery is present on page")
    public void user_moves_to_categories_section_click_on_manufacturing_processing_machinery_verify_the_keyword_manufacturing_processing_machinery_is_present_on_page() {
        test = Hooks.report.createTest("Testcase to verify the Manufacturing & Processing Machinery page");
        home.clickonManufacturing(test);
    }
    @When("user moves to categories section click on Consumer Electronics, verify the keyword Consumer Electronics is present on page")
    public void user_moves_to_categories_section_click_on_consumer_electronics_verify_the_keyword_consumer_electronics_is_present_on_page() {
        test = Hooks.report.createTest("Testcase to verify the Consumer Electronics page");
        home.clickConsumerEle(test);
    }
    @When("user moves to categories section click on Industrial Equipment & Components, verify the keyword Industrial Equipment & Components is present on page")
    public void user_moves_to_categories_section_click_on_industrial_equipment_components_verify_the_keyword_industrial_equipment_components_is_present_on_page() {
        test = Hooks.report.createTest("Testcase to verify Industrial Equipment & Components page");
        home.clickIndustrial(test);
    }
    @When("user moves to categories section click on Electrical & Electronics, verify the keyword Electrical & Electronics is present on page")
    public void user_moves_to_categories_section_click_on_electrical_electronics_verify_the_keyword_electrical_electronics_is_present_on_page() {
        test = Hooks.report.createTest("Testcase to verify the Electrical & Electronics page");
        home.clickElectrical(test);
    }
    @When("user moves to categories section click on Construction & Decoration, verify the keyword Construction & Decoration is present on page")
    public void user_moves_to_categories_section_click_on_construction_decoration_verify_the_keyword_construction_decoration_is_present_on_page() {
        test = Hooks.report.createTest("Testcase to verify the Construction & Decoration page");
        home.clickConstruction(test);
    }
    @When("user moves to categories section click on Light Industry & Daily Use, verify the keyword Light Industry & Daily Use is present on page")
    public void user_moves_to_categories_section_click_on_light_industry_daily_use_verify_the_keyword_light_industry_daily_use_is_present_on_page() {
        test = Hooks.report.createTest("Testcase to verify the Light Industry & Daily Use page");
        home.clickLightIndustry(test);
    }
    @When("user moves to categories section click on Auto, Motorcycle Parts & Accessories, verify the keyword Auto, Motorcycle Parts & Accessories is present on page")
    public void user_moves_to_categories_section_click_on_auto_motorcycle_parts_accessories_verify_the_keyword_auto_motorcycle_parts_accessories_is_present_on_page() {
        test = Hooks.report.createTest("Testcase to verify the Auto, Motorcycle Parts & Accessories page");
        home.clickAutoMotorCycle(test);
    }
    @When("user moves to categories section click on Apparel & Accessories, verify the keyword Apparel & Accessories is present on page")
    public void user_moves_to_categories_section_click_on_apparel_accessories_verify_the_keyword_apparel_accessories_is_present_on_page() {
        test = Hooks.report.createTest("Testcase to verify the Apparel & Accessories page");
        home.clickApparelAccessorices(test);
    }
    @When("user moves to categories section click on Lights & Lighting, verify the keyword Lights & Lighting is present on page")
    public void user_moves_to_categories_section_click_on_lights_lighting_verify_the_keyword_lights_lighting_is_present_on_page() {
        test = Hooks.report.createTest("Testcase to verify the Lights & Lighting page");
        home.clickLightandLightinig(test);
    }

    @When("user moves to categories section click on Sporting Goods & Recreation, verify the keyword Sporting Goods & Recreation is present on")
    public void user_moves_to_categories_section_click_on_sporting_goods_recreation_verify_the_keyword_sporting_goods_recreation_is_present_on() {
        test = Hooks.report.createTest("Testcase to verify the Sporting Goods & Recreation page");
        home.clickSportingGood(test);
    }
}
