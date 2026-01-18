package pages;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.SignInPageLocators;
import uistore.SpicesResultpageLocators;
import utils.Base;

import utils.WebDriverAssistance;

public class SpicesResultpage extends Base{

    WebDriverAssistance driverAsst=new WebDriverAssistance();
    SpicesResultpageLocators spice=new SpicesResultpageLocators();
    SignInPageLocators sign=new SignInPageLocators();
    Homepage home=new Homepage();

    /* created by=Abhishek Kumar Singh
     * date=16/04/2024
     * last modified date=18/04/2024
     * purpose=to verify the first product name after search spices
     */
    public void verifyProductName(ExtentTest test){
        driverAsst.waitForElementToBeVisible(spice.firstitem, 5);
        String testDesc="first item";
        driverAsst.clickOnElement(spice.firstitem,testDesc,test);
        driverAsst.switchToNewWindow();
        driverAsst.waitForElementToBeVisible(spice.firstProductTitle,20);
        String txt=driverAsst.getText(spice.firstProductTitle,test);
        String title=driver.getTitle();
        if(title.contains(txt)){
            test.log(Status.PASS,"Product title verified");
        } else{
            test.log(Status.FAIL,"Product title is not verified");
        }
    }

    public void clickContactnow(ExtentTest test){
        String testDesc="contact now";
        driverAsst.clickOnElement(spice.contactnow,testDesc,test);
        driverAsst.switchToNewWindow();
    }
}
