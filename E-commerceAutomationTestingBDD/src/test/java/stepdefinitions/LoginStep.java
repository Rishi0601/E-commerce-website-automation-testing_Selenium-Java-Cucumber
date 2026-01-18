package stepdefinitions;
import io.cucumber.java.en.Then;

import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.When;
import pages.*;
public class LoginStep {
    ExtentTest test;
    Homepage hp= new Homepage();
    SignInpage sp = new SignInpage();
    LanguagepageAfterJoinIn lang=new LanguagepageAfterJoinIn();

    @When("user is able to verify signIn or Join Button validates from {string} {string} from excel")
    public void user_is_able_to_verify_sign_in_or_join_button_validates_from_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for sigin or join button tc2");
       lang.preSteps(test);
        
    }

    @Then("the user verifies Create Account page in new page and validate from {string} and {string} from Excel")
    public void the_user_verifies_create_account_page_in_new_page_and_validate_from_and_from_excel(String string, String string2) {
        sp.verifyCreateAccount(test, string, string2);
    }

    @Then("user is able verify sigin page and validates from {string} {string} from excel")
    public void user_is_able_verify_sigin_page_and_validates_from_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for signin page tc2");
        sp.verifySignInButtonTextInPage(test,row,col);
        
    }
    @Then("user should find Email box")
    public void user_should_find_email_box() {
        test= Hooks.report.createTest("Testcase for Email tc2");
        sp.verifyEmailBoxVisibility(test);
        
    }
    @When("user is able to verify Verification code and validates from {string} {string} {string} {string}  from excel")
    public void user_is_able_to_verify_verification_code_and_validates_from_from_excel(String row, String col, String row1, String col1) {
        test= Hooks.report.createTest("Testcase for verificationcode tc2");
        sp.verifyVerificationCode(test,row,col,row1,col1);
        
    }
    @Then("user is able to signin with invalid credentials and validates from {string} {string} {string} {string} {string} {string} from excel")
    public void user_is_able_to_signin_with_invalid_credentials_and_validates_from_from_excel(String row, String col, String row1, String col1, String row2, String col2) {
        test= Hooks.report.createTest("Testcase for invalid credentails tc2");
        sp.clickOnSignInNowWrongIdPass(test, row, col, row1, col1, row2, col2);
    }
    @Then("user is able to signin with  valid credentials and validates from {string} {string} {string} {string} {string} {string} from excel")
    public void user_is_able_to_signin_with_valid_credentials_and_validates_from_from_excel(String row, String col, String row1, String col1, String row2, String col2) {
        test= Hooks.report.createTest("Testcase for valid credentials tc2");
        sp.clickOnSignInNowCorrectIdPass(test, row, col, row1, col1, row2, col2);
    }
    @Then("user clicks on forget password and validates from {string} {string} from excel")
    public void user_clicks_on_forget_password_and_validates_from_from_excel(String row, String col) {
        test= Hooks.report.createTest("Testcase for forget password tc2");
        sp.forgetPass(test, row, col);
    }
}
