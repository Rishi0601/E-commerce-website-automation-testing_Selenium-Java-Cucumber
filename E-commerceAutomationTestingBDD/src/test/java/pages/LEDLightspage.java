package pages;

import org.junit.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.FillformPageLocators;
import uistore.HomepageLocators;
import uistore.LEDLightsPageLocators;
import uistore.SignInPageLocators;
import utils.Base;
import utils.ExcelUtils;
import utils.ExtentReporter;
import utils.WebDriverAssistance;

public class LEDLightspage extends Base{

    WebDriverAssistance driverAsst=new WebDriverAssistance();
    HomepageLocators home=new HomepageLocators();
    LEDLightsPageLocators light=new LEDLightsPageLocators();
    FillformPageLocators form=new FillformPageLocators();
    SignInPageLocators sign=new SignInPageLocators();
    LEDLightsPageLocators led=new LEDLightsPageLocators();
    FillFormpage fill=new FillFormpage();
    String filePath=System.getProperty("user.dir")+"/testdata/testdata.xlsx";

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check the search results contains keyword
     */
    public void verifyLEDLightsKeyword(ExtentTest test, String row, String col){
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String expected = ExcelUtils.readdata(filePath,"Sheet1",r,c);
            driverAsst.waitForElementToBeVisible(led.ledlightsLabel,10);
            String actual=driverAsst.getText(led.ledlightsLabel,test);
            try{    
                Assert.assertEquals(actual, expected);
                test.log(Status.PASS,"'LED Lights' keyword is present");
            } catch(Error e){
                test.log(Status.FAIL, "'LED Lights' keyword is not present");
                ExtentReporter.attachScreenshotToReport(test, driver, "led lights");
            }
        } catch(Exception e){}
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check the filter is choosen correctly after product details search
     */
    public void clickOnMoreAndStripLight(ExtentTest test){
        driverAsst.waitForElementToBeVisible(light.more,10);
        String testDescMore="more";
        String testDescStripLight="striplight";
        driverAsst.clickOnElement(light.more, testDescMore,test);
        driverAsst.clickOnElement(light.striplight,testDescStripLight,test);
    }

    public void verifyContactNow(ExtentTest test){
        try{
            String testDescContactNow="Contact Now";
            driverAsst.clickOnElement(light.contactNow,testDescContactNow,test);
            driverAsst.switchToNewWindow();
            driverAsst.waitForElementToBeVisible(form.content,10);        
            Boolean display=driver.findElement(form.content).isDisplayed();
            try{    
                Assert.assertEquals(display, true);
                test.log(Status.PASS,"Contact Page is present present");
            } catch(Error e){
                test.log(Status.FAIL, "Contact Page is not present");
                ExtentReporter.attachScreenshotToReport(test, driver, "contact page");
            }
        } catch(Exception e){}
    }

    public void verifyLEDLightTube(ExtentTest test, String row, String col){
        try{
            driverAsst.waitForElementToBeVisible(led.verifyledkeyword, 10);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            driverAsst.waitForElementToBeVisible(led.ledlightTube,10);
            String actual=driverAsst.getText(led.ledlightTubeLabel,test);
            try{
                Assert.assertEquals(actual.trim(),expected.trim());
                test.log(Status.PASS, "'LED Light Tube' verified");
            } catch(Error e){
                test.log(Status.FAIL, "'LED Light Tube' not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "led tube");
            }
        } catch(Exception e){}
    } 
}
