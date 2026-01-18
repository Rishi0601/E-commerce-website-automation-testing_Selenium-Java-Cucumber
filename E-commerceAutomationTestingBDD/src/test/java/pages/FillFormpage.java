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
import utils.TakeScreenshot;
import utils.WebDriverAssistance;

public class FillFormpage extends Base{
    
    WebDriverAssistance driverAsst=new WebDriverAssistance();
    HomepageLocators home=new HomepageLocators();
    LEDLightsPageLocators light=new LEDLightsPageLocators();
    FillformPageLocators form=new FillformPageLocators();
    SignInPageLocators sign=new SignInPageLocators();
    LEDLightsPageLocators led=new LEDLightsPageLocators();
    String filePath=System.getProperty("user.dir")+"/testdata/testdata.xlsx";
    
    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=method to fill content form for contacting 
     */
    public void contentFill(ExtentTest test, String row, String col, String row1, String col1){
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            int r1=Integer.parseInt(row1);
            int c1=Integer.parseInt(col1);
            String testDescContent="content";
            String testDescEmail="email";
            String testDescSendInquiry="Send Inquiry working";
            String val=ExcelUtils.readdata(filePath,"Sheet1",r,c);
            String val1=ExcelUtils.readdata(filePath,"Sheet1",r1,c1);
            driverAsst.sendKeys(form.content,val,testDescContent,test);
            driverAsst.sendKeys(form.email,val1,testDescEmail,test);
            driverAsst.clickOnElement(form.sendInquiry,testDescSendInquiry,test);
        } catch(Exception e){}
    }

    public void fillForm(ExtentTest test,String row, String col, String row1, String col1,String row2, String col2, String row3, String col3){
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            int r1=Integer.parseInt(row1);
            int c1=Integer.parseInt(col1);
            int r2=Integer.parseInt(row2);
            int c2=Integer.parseInt(col2);
            int r3=Integer.parseInt(row3);
            int c3=Integer.parseInt(col3);
            String testDescFullname="full name";
            String testDescCompname="company name";
            String testDescContact="contact info";
            String testDescWebsite="website field";
            String testDescSendInquiry="Send Inquiry";
            String val=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String val1=ExcelUtils.readdata(filePath, "Sheet1", r1, c1);
            String val2=ExcelUtils.readdata(filePath, "Sheet1", r2, c2);
            String val3=ExcelUtils.readdata(filePath, "Sheet1", r3, c3);
            driverAsst.waitForElementToBeVisible(form.fullName,20);
            driverAsst.sendKeys(form.fullName, val,testDescFullname,test);
            driverAsst.sendKeys(form.companyName, val1,testDescCompname,test);
            driverAsst.sendKeys(form.contactNo, val2,testDescContact,test);
            driverAsst.sendKeys(form.website, val3,testDescWebsite,test);
            driverAsst.clickOnElement(form.sendInquiry,testDescSendInquiry,test);
        } catch(Exception e){}
    }

    public void verifySuccessMessage(ExtentTest test, String row, String col){
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String expected=ExcelUtils.readdata(filePath,"Sheet1",r,c);
            driverAsst.waitForElementToBeVisible(form.successMsg,10);
            String actual=driverAsst.getText(form.successMsg,test);
            try{    
                Assert.assertEquals(actual, expected);
                test.log(Status.PASS,"Registration is succesful");
            } catch(Error e){
                test.log(Status.FAIL, "Registration is not succesful");
                ExtentReporter.attachScreenshotToReport(test, driver, "registration");
            }
            TakeScreenshot.takeScreenshot("ss1");
        } catch(Exception e){}
    }

    public void gotoHomepage(ExtentTest test){
        String testDescLogo="website logo";
        driverAsst.clickOnElement(form.logo, testDescLogo, test);
    }
}
