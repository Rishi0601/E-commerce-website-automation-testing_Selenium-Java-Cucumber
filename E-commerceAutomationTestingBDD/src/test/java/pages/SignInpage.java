package pages;

import org.junit.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.ElectronicsPageLocators;
import uistore.FillformPageLocators;
import uistore.HomepageLocators;
import uistore.LEDLightsPageLocators;
import uistore.SignInPageLocators;
import utils.Base;
import utils.ExcelUtils;
import utils.ExtentReporter;
import utils.WebDriverAssistance;

public class SignInpage extends Base{

    WebDriverAssistance driverAsst=new WebDriverAssistance();
    HomepageLocators home=new HomepageLocators();
    ElectronicsPageLocators electronics=new ElectronicsPageLocators();
    FillformPageLocators form=new FillformPageLocators();
    SignInPageLocators signin=new SignInPageLocators();
    LEDLightsPageLocators led=new LEDLightsPageLocators();
    String filePath=System.getProperty("user.dir")+"/testdata/testdata.xlsx";

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to verify Create Account text in join free
     */
    public void verifyCreateAccount(ExtentTest test,String row,String col){
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String input=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String testDesc="Join free";
            driverAsst.clickOnElement(home.clickJoinFree,testDesc,test);
            String verifyAccount= driverAsst.getText(signin.verifyAccount,test);
            try{
                Assert.assertEquals(verifyAccount, input);
                test.log(Status.PASS,"'Create Account' is verified");
            } catch(Error e){
                test.log(Status.FAIL,"'Create Account' is not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "create acc");
            }
            driverAsst.clickOnElement(signin.nextButton, "Next button", test);
            driver.navigate().back();
        } catch(Exception e){}
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to verify Sign In Now text in join free
     */
    public void verifySignInButtonTextInPage(ExtentTest test,String row,String col) {
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String input=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String testDesc="Sign In Now";
            driverAsst.clickOnElement(signin.hoverOnSign,testDesc,test);    
            String actual=driverAsst.getText(signin.loginButton,test);
            try{
                Assert.assertEquals(actual,input);
                test.log(Status.PASS,"Sign In Now' verified");
            } catch(Error e){
                test.log(Status.FAIL,"Sign In' not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "sign in now");
            }
            driver.navigate().back();
        } catch(Exception e){}
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to verify email box in join free
     */
    public void verifyEmailBoxVisibility(ExtentTest test){
        try{
            driverAsst.waitForElementToBeVisible(home.hoverOverSignInJoinIn,20);
            driverAsst.hoverOverElement(home.hoverOverSignInJoinIn,test);
            String testDesc="Join Free";
            driverAsst.clickOnElement(home.clickJoinFree,testDesc,test);
            driverAsst.waitForElementToBeVisible(signin.identifyEmail, 10);
            Boolean display=driver.findElement(signin.enterEmail).isDisplayed();
            try{
                Assert.assertEquals(display,true);
                test.log(Status.PASS,"Email box is present");
            } catch(Error e){
                test.log(Status.FAIL,"Email box is not present");
                ExtentReporter.attachScreenshotToReport(test, driver, "email");
            }
        } catch(Exception e){}
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to verify verification code box in join free
     */
    public void verifyVerificationCode(ExtentTest test,String row,String col,String row2,String col2){
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            int r1=Integer.parseInt(row2);
            int c1=Integer.parseInt(col2);
            String val=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r1, c1);
            String testDescEmail="Email";
            driverAsst.sendKeys(signin.enterEmail, val,testDescEmail,test);
            String testDescCheckbox="I agree checkbox";
            driverAsst.javascriptClick(signin.agreeCheckBox,testDescCheckbox,test);
            String testDescNextBtn="next button";
            driverAsst.clickOnElement(signin.nextButton,testDescNextBtn,test);
            driverAsst.waitForElementToBeVisible(signin.checkVerifactionText, 10);
            String actual=driverAsst.getText(signin.checkVerifactionText,test);
            try{
                Assert.assertEquals(actual,expected);
                test.log(Status.PASS,"'Please enter the verification code.' is verified");
            } catch(Error e){
                test.log(Status.FAIL,"'Please enter the verification code.' is not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "verification");
            }
        } catch(Exception e){}
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to verify Sign In with wrong credentials
     */
    public void clickOnSignInNowWrongIdPass(ExtentTest test,String row,String col,String row1,String col1,String row2,String col2){
        try{
            String testDesc="Click on Sign in working";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            int r1=Integer.parseInt(row1);
            int c1=Integer.parseInt(col1);
            int r2=Integer.parseInt(row2);
            int c2=Integer.parseInt(col2);
            driverAsst.clickOnElement(signin.signInNow,testDesc,test);
            String val=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String testDescUsername="Username";
            driverAsst.sendKeys(signin.enterUserName, val, testDescUsername,test);
            String readVal=ExcelUtils.readdata(filePath,"Sheet1",r1,c1);
            String testDescPassword="Password";
            driverAsst.sendKeys(signin.enterPass,readVal,testDescPassword,test);
            driverAsst.javascriptClick(signin.loginButton,testDesc,test);
            driverAsst.waitForElementToBeVisible(signin.errorMessage, 10);
            String errorMessage=driverAsst.getText(signin.errorMessage,test);
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r2, c2);
            try{
                Assert.assertEquals(errorMessage,expected);
                test.log(Status.PASS,"Error message 'Incorrect Password.' verified for wrong password");
            } catch(Exception  e){
                test.log(Status.FAIL,"Error message not verified for wrong password");
                ExtentReporter.attachScreenshotToReport(test, driver, "password");
            }
        } catch(Exception e){}
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to verify Sign In with correct credentials
     */
    public void clickOnSignInNowCorrectIdPass(ExtentTest test,String row,String col,String row1,String col1,String row2,String col2){
        try{

            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            int r1=Integer.parseInt(row1);
            int c1=Integer.parseInt(col1);
            int r2=Integer.parseInt(row2);
            int c2=Integer.parseInt(col2);
            String testDesc="Sign in";
            driverAsst.clickOnElement(signin.signInNow,testDesc,test);
            driverAsst.waitForElementToBeVisible(signin.enterUserName,10);
            String val=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String testDescUsername="Username";
            driverAsst.sendKeys(signin.enterUserName, val, testDescUsername,test);
            String val2=ExcelUtils.readdata(filePath,"Sheet1",r1,c1);
            String testDescPassword="Password";
            driverAsst.sendKeys(signin.enterPass,val2,testDescPassword,test);
            String testDescLoginBtn="login button";
            driverAsst.wait(5);
            driverAsst.javascriptClick(signin.loginButton,testDescLoginBtn,test);
            driver.navigate().refresh();
            driverAsst.waitForElementToBeVisible(signin.hoverAccount,15);
            String accountHolderName=driverAsst.getText(signin.userName,test);
            String val3=ExcelUtils.readdata(filePath, "Sheet1", r2, c2);
            try{
                Assert.assertEquals(accountHolderName,val3);
                test.log(Status.PASS,"User verified");
            } catch(Exception  e){
                test.log(Status.FAIL,"User not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "user");
            }
        } catch(Exception e){}
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to
     */
    public void forgetPass(ExtentTest test,String row,String col){
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String val3=ExcelUtils.readdata(filePath,"Sheet1",r,c);
            String testDescLoginBtn="login button";
            String testDescForgetPassword="forget password button";
            String testDescContinueBtn="continue button";
            driverAsst.clickOnElement(signin.loginButton,testDescLoginBtn,test);
            driverAsst.clickOnElement(signin.forgetPass,testDescForgetPassword,test);
            driverAsst.clickOnElement(signin.continueButton,testDescContinueBtn,test);
            String failedLogin=driverAsst.getText(signin.verifyText,test);
            try{
                Assert.assertEquals(failedLogin,val3);
                test.log(Status.PASS,"Error message verified for wrong email");
            } catch(Exception  e){
                test.log(Status.FAIL,"Error message not verified for wrong email");
                ExtentReporter.attachScreenshotToReport(test, driver, "wrong email");
            }
        } catch(Exception e){}
    }
}