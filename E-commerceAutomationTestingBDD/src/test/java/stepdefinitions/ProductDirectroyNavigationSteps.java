package stepdefinitions;
import pages.*;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductDirectroyNavigationSteps {

    ExtentTest test;
    ProductDirectorypage prod = new ProductDirectorypage();
    Homepage home=new Homepage();
    
    @When("the user hovers over the buyer module and clicks on Product Directory")
    public void the_user_hovers_over_the_buyer_module_and_clicks_on_product_directory() {
        test=  Hooks.report.createTest("Testcase for Product Directory link tc10");
        prod.hoveroverBuyerAndClickProductDir(test);
    }

    @Then("the user clicks on Machine Tools link and validates from {string} {string} from Excel")
    public void the_user_clicks_on_machine_tools_link_and_validates_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Machine Tools link tc10");
        prod.clickmachineTools(test, row, col);
    
    }

    @Then("the user clicks on Engineering & Construction Machinery link and validates from {string} {string} from Excel")
    public void the_user_clicks_on_engineering_construction_machinery_link_and_validates_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Engineering & Constructionlink tc10");
        prod.clickEnggandConst(test, row, col);
    }

    @Then("the user clicks on Woodworking Machinery link and validates from {string} {string} from Excel")
    public void the_user_clicks_on_woodworking_machinery_link_and_validates_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Woodworking Machinery link tc10");
        prod.clickWoodWorkingandMachinery(test, row, col);
    }

    @Then("the user clicks on Plastic Machinery link and validates from {string} {string} from Excel")
    public void the_user_clicks_on_plastic_machinery_link_and_validates_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Plastic Machinery link tc10");
        prod.clickPlasticMachinery(test,row,col);
    }

    @Then("the user clicks on Metallic Processing Machinery link and validates from {string} {string} from Excel")
    public void the_user_clicks_on_metallic_processing_machinery_link_and_validates_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Metallic Processing Machinery link tc10");
        prod.clickMettalicProcessMachinery(test, row, col);
    }

    @Then("the user clicks on Mould link and validates from {string} {string} from Excel")
    public void the_user_clicks_on_mould_link_and_validates_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Mould link tc10");
        prod.clickMould(test, row, col);
    }

    @Then("the user clicks on Laser Equipment link and validates from {string} {string} from Excel")
    public void the_user_clicks_on_laser_equipment_link_and_validates_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Laser Equipment link tc10");
        prod.clickLaser(test, row, col);
    }

    @Then("the user clicks on Casting & Forging link and validates from {string} {string} from Excel")
    public void the_user_clicks_on_casting_forging_link_and_validates_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Casting & Forging link tc10");
        prod.clickCastingndForeign(test, row, col);
    }

    @Then("the user  clicks on Agricultural Machinery link and validates from {string} {string} from Excel")
    public void the_user_clicks_on_agricultural_machinery_link_and_validates_from_from_excel(String row, String col) {
        test=  Hooks.report.createTest("Testcase for Agricultural Machinery  link tc10");
        prod.clickAgricultural(test, row, col);
    }

    @When("hover on buyer click on New User Guide and verify {string} {string} from excel")
    public void hover_on_buyer_click_on_new_user_guide_and_verify_from_excel(String row, String col)  {
        test = Hooks.report.createTest("Testcase for hovering buyer and clicking on New User Guide");
        prod.newUserandVerify(test, row, col);
    }

    @Then("user should verify the url contains text {string} {string} from excel and confirm the presence of title on page")
    public void user_should_verify_the_url_contains_text_from_excel_and_confirm_the_presence_of_title_on_page(String row, String col) {
        test = Hooks.report.createTest("Testcase to verify url contains text and verify page");
        prod.newUserPage(test, row, col);
    }
    @When("click on site logo to go back to homepage")
    public void click_on_site_logo_to_go_back_to_homepage() {
        prod.backButton(test);
    }
    @When("hover on buyer click on Audited Suppliers Reports and verify {string} {string} from excel")
    public void hover_on_buyer_click_on_audited_suppliers_reports_and_verify_from_excel(String row, String col) {
        test = Hooks.report.createTest("Testcase for hovering buyer and clicking on Audited Suppliers' Report");
        prod.auditSupply(test, row, col);
    }
     
    @Then("user should verify the url contains text {string} {string} from excel and check the title and relevent content on the page")
    public void user_should_verify_the_url_contains_text_from_excel_and_check_the_title_and_relevent_content_on_the_page(String row, String col){
        test = Hooks.report.createTest("Testcase to verify url contains text and verify psge");
        prod.auditSupplyPage(test, row, col);
    }
    @When("hover on buyer click on Meet Suppliers and verify {string} {string} from excel")
    public void hover_on_buyer_click_on_meet_suppliers_and_verify_from_excel(String row, String col) {
        test = Hooks.report.createTest("Testcase for hovering on buyer and clicking on Meet Supplier");
        prod.meetSupplier(test, row, col);
    }
    
    @Then("user should verify the url contains text {string} {string} from excel and check the title and appropriate content on the page")
    public void user_should_verify_the_url_contains_text_from_excel_and_check_the_title_and_appropriate_content_on_the_page(String row, String col) {
        test = Hooks.report.createTest("Testcase to verify the url contains text");
        prod.meetSupplyPage(test, row, col);
    }    
}
