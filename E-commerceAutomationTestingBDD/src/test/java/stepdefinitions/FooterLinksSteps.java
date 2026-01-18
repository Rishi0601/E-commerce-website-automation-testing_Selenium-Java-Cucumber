package stepdefinitions;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.When;
import pages.Homepage;
import io.cucumber.java.en.Then;
public class FooterLinksSteps{
    ExtentTest test;
    String filePath=System.getProperty("user.dir")+"/testdata/testdata.xlsx";
    Homepage hp = new Homepage();

    @Then("the user clicks on the Furniture link and verifies Furniture page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_furniture_link_and_verifies_furniture_page_from_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for furniture link tc8");
        hp.clickOnFurnitureAndVerifyPage(test,row,col);
        
    
    }
    @When("the user clicks on the Apparel & Clothing  link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_apparel_clothing_link_and_verifies_page_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for apparel & Clothing  link tc8");
    hp.clickOnApparalAndVerify(test, row, col);

    }
    @Then("the user clicks on the Auto Parts & Accessories  link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_auto_parts_accessories_link_and_verifies_page_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Auto Parts link tc8");
        hp.clickOnAutoParts(test, row, col);
    
    }
    @Then("the user clicks on the Bags, Cases & Luggages link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_bags_cases_luggages_link_and_verifies_page_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Bags link tc8");
        hp.clickOnBags(test, row, col);
    
    }
    @Then("the user clicks on the Computer Products link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_computer_products_link_and_verifies_page_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Computer Products link tc8");
        hp.clickOnComputerProducts(test, row, col);
    
    }
    @Then("the user clicks on the Consumer Electronics link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_consumer_electronics_link_and_verifies_page_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Consumer Electronics link tc8");
        hp.clickOnConsumerElectronics(test, row, col);
    
    }
    @Then("the user clicks on the Electrical Equipment link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_electrical_equipment_link_and_verifies_page_from_from_excel(String row, String col) {
        test=   Hooks.report.createTest("Testcase for Electrical Equipment link tc8");
        hp.clickOnElectricalEquipment(test, row, col);
    
    }
    @Then("the user clicks on the Electronic Components link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_electronic_components_link_and_verifies_page_from_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for Electronic Components link tc8");
        hp.clickOnElectronicComponent( test ,row, col);
    
    }
    @Then("the user clicks on the Gifts, Crafts & Collectibles link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_gifts_crafts_collectibles_link_and_verifies_page_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Gifts, Crafts link tc8");
        hp.clickOnGiftsCrafts(test, row, col);
    
    }
    @Then("the user clicks on the Motorcycles & Scooters link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_motorcycles_scooters_link_and_verifies_page_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Motorcycles & Scooters link tc8");
        hp.clickOnMotorCyclesAndScooters(test, row, col);
    
    }
    @Then("the user clicks on the Sealing, Packaging, Storage & Shelving link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_sealing_packaging_storage_shelving_link_and_verifies_page_from_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for Sealing, Packaging,  link tc8");
        hp.clickOnSealingPackaging(test, row, col);
    
    }
    @Then("the user clicks on the Building Materials & Supplies link and verifies  page from {string} {string}  from Excel")
    public void the_user_clicks_on_the_building_materials_supplies_link_and_verifies_page_from_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for Building Materials link tc8");
        hp.clickOnBuildingMaterials(test, row, col);
    }
}