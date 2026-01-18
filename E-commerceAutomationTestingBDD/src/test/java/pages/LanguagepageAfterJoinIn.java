package pages;

import org.junit.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.*;
import utils.*;

public class LanguagepageAfterJoinIn extends Base  {

    WebDriverAssistance wh= new WebDriverAssistance();
    HomepageLocators home=new HomepageLocators();
    LanguagepageAfterJoinInLocators lang=new LanguagepageAfterJoinInLocators();
    SignInPageLocators signin=new SignInPageLocators();
    String filePath=System.getProperty("user.dir")+"/testdata/testdata.xlsx";
        
    public void  preSteps(ExtentTest test){
        wh.waitForElementToBeVisible(home.hoverOverSignInJoinIn, 20);
        wh.hoverOverElement(home.hoverOverSignInJoinIn,test);         
    }

    public void  selectEspanolAndVerify(ExtentTest test,String row,String col){
        try{
            wh.hoverOverElement(lang.hoverOnDropdown,test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String input=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String testDesc="Spanish";
            wh.clickOnElement(lang.Espanol,testDesc,test);
            String actual=wh.getText(lang.submit,test);
            try {
                Assert.assertEquals(actual, input);
                test.log(Status.PASS,"selected Espanol and verified spanish");
            } catch (Error e) {
                test.log(Status.FAIL,"unable to select Espanol and verify");
                ExtentReporter.attachScreenshotToReport(test, driver, "spanish");
            }
        } catch(Exception e){}
    }

    public void  selectFrenchAndVerify(ExtentTest test,String row,String col) {
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            wh.hoverOverElement(lang.hoverOnDropdown,test);
            String testDesc="French";
            String input=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            wh.clickOnElement(lang.Français,testDesc,test);
            String actual=wh.getText(lang.submit,test);
    
            try {
                Assert.assertEquals(actual, input);
                test.log(Status.PASS,"selected Francias and verified French");
            } catch (Error e) {
                test.log(Status.FAIL,"unable to select Francias and verify");
                ExtentReporter.attachScreenshotToReport(test, driver, "french");
            }
        } catch(Exception e){}
    }

    public void  selectDeutschAndVerify(ExtentTest test,String row,String col) {
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            wh.hoverOverElement(lang.hoverOnDropdown,test);
            String input=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String testDesc="Deutsch";
            wh.clickOnElement(lang.Deutsch,testDesc,test);
            String actual=wh.getText(lang.submit,test);
            //System.out.println(actual);

            try {
                Assert.assertEquals(actual, input);
                test.log(Status.PASS,"selected Deutsch and verified Danish");
            } catch (Error e) {
                test.log(Status.FAIL,"unable to select Deutsch and verify");
                ExtentReporter.attachScreenshotToReport(test, driver, "deutsch");
            } 
        } catch(Exception e){}
    }

    public void  selectRussianAndVerify(ExtentTest test,String row,String col) {
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            wh.hoverOverElement(lang.hoverOnDropdown,test);
            String input=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String testDesc="Russian";
            wh.clickOnElement(lang.Russian,testDesc,test);
            String actual=wh.getText(lang.submit,test);
            //System.out.println(actual);

            try {
                Assert.assertEquals(actual, input);
                test.log(Status.PASS,"selected Russian and verified Russian");
            } catch (Error e) {
                test.log(Status.FAIL,"unable to select Russian and verify");                
                ExtentReporter.attachScreenshotToReport(test, driver, "russian");
            } catch(Exception e){}
        } catch(Exception e){}
    }

    public void  selectJapaneseAndVerify(ExtentTest test,String row,String col) {
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            wh.hoverOverElement(lang.hoverOnDropdown,test);            
            String input=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String testDesc="Japanese";
            wh.clickOnElement(lang.Japanese,testDesc,test);
            String actual=wh.getText(lang.submit,test);
            //System.out.println(actual);

            try {
                Assert.assertEquals(actual, input);
                test.log(Status.PASS,"selected Japanese and verified Japanese");
            } catch (Error e) {
                test.log(Status.FAIL,"unable to select Japanense and verify");
                ExtentReporter.attachScreenshotToReport(test, driver, "japanese");
            }
        } catch(Exception e){}
    }

    public void  selectEnglishAndVerify(ExtentTest test,String row,String col){
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            wh.hoverOverElement(lang.hoverOnDropdown,test);            
            String input=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String testDesc="English";
            wh.clickOnElement(lang.English,testDesc,test);
            String actual=wh.getText(lang.submit,test);
            //System.out.println(actual);

            try {
                Assert.assertEquals(actual, input);
                test.log(Status.PASS,"selected English and verified English");
            } catch (Error e) {
                test.log(Status.FAIL,"unable to select english and verify");
                ExtentReporter.attachScreenshotToReport(test, driver, "english");
            }
        } catch(Exception e){}
    } 
}