package stepdefinitions;

import io.cucumber.java.en.When;
import pages.Homepage;
import pages.LanguagepageAfterJoinIn;
import pages.SignInpage;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Then;

public class LanguageChangeSteps {

    ExtentTest test;
    SignInpage sign=new SignInpage();
    LanguagepageAfterJoinIn lang=new LanguagepageAfterJoinIn();
    Homepage home=new Homepage();

    @When("the user clicks on Sign In on the homepage")
    public void the_user_clicks_on_sign_in_on_the_homepage() {
        test=Hooks.report.createTest("Testcase to click on Sign In on homepage working or not");
        home.clickOnSignIn(test);
    }
    
    @Then("from the language hover dropdown the user selects Español and verifies the page language and validate from {string} and {string} from Excel")
    public void from_the_language_hover_dropdown_the_user_selects_español_and_verifies_the_page_language_and_validate_from_and_from_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase for verifying Español TC5");
        lang.selectEspanolAndVerify(test, string, string2);
    }

    @Then("from the language hover dropdown the user selects Français and verifies the page language and validate from {string} and {string} from Excel")
    public void from_the_language_hover_dropdown_the_user_selects_français_and_verifies_the_page_language_and_validate_from_and_from_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase for verifying français TC5");
        lang.selectFrenchAndVerify(test, string, string2);
    }

    @Then("from the language hover dropdown the user selects Deutsch and verifies the page language and validate from {string} and {string} from Excel")
    public void from_the_language_hover_dropdown_the_user_selects_deutsch_and_verifies_the_page_language_and_validate_from_and_from_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase for verifying deutsch TC5");
        lang.selectDeutschAndVerify(test, string, string2);
    }

    @Then("from the language hover dropdown the user selects Русский язык and verifies the page language and validate from {string} and {string} from Excel")
    public void from_the_language_hover_dropdown_the_user_selects_русский_язык_and_verifies_the_page_language_and_validate_from_and_from_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase for verifying русский язык TC5");
        lang.selectRussianAndVerify(test, string, string2);
    }

    @Then("from the language hover dropdown the user selects 日本語 and verifies the page language and validate from {string} and {string} from Excel")
    public void from_the_language_hover_dropdown_the_user_selects_日本語_and_verifies_the_page_language_and_validate_from_and_from_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase for verifying 日本語 TC5");
        lang.selectJapaneseAndVerify(test, string, string2);
    }

    @Then("from the language hover dropdown the user selects English and verifies the page language and validate from {string} and {string} from Excel")
    public void from_the_language_hover_dropdown_the_user_selects_english_and_verifies_the_page_language_and_validate_from_and_from_excel(String string, String string2) {
        test=Hooks.report.createTest("Testcase for verifying English TC5");
        lang.selectEnglishAndVerify(test, string, string2);
    }
}
