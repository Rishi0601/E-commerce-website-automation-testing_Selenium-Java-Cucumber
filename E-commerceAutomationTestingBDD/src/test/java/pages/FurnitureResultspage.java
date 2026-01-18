package pages;


import org.junit.Assert;


import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.FurnitureResultsPageLocators;
import uistore.HomepageLocators;
import utils.Base;
import utils.ExcelUtils;
import utils.LoggerHandler;
import utils.TakeScreenshot;
import utils.WebDriverAssistance;

public class FurnitureResultspage extends Base{
    
    WebDriverAssistance driverAsst=new WebDriverAssistance();
    FurnitureResultsPageLocators furniture=new FurnitureResultsPageLocators();
    HomepageLocators home=new HomepageLocators();
    String filePath=System.getProperty("user.dir")+"/testdata/testdata.xlsx";

    /* created by=Sai Chandu A
     * date=18/04/2024
     * last modified date=18/04/2024
     * purpose=to perform furniture validation
     */
    public void searchAndValidateResults(ExtentTest test,String row,String col){
        int r=Integer.parseInt(row);
        int c=Integer.parseInt(col);
        String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
        driverAsst.clickOnElement(home.searchBar,"Search Bar",test);
        driverAsst.sendKeys(home.searchBar,expected,"values", test);
        driverAsst.clickOnElement(home.searchButton,"Search Icon",test);
        driverAsst.waitForElementToBeVisible(furniture.furniture,10);
        try{
            String actual=driverAsst.getText(furniture.furniture,test);
            Assert.assertEquals(actual,expected);
            test.log(Status.PASS, "furniture validation completed");
            LoggerHandler.info("furniture validation completed");
        } catch(Error e){
            test.log(Status.FAIL, "furniture validation not completed");
            LoggerHandler.error("furniture validation not completed");
        }
    }
        
    /* created by=Sai Chandu A
     * date=18/04/2024
     * last modified date=18/04/2024
     * purpose=to perform verify furniture
     */
    public void verifyLivingRoomFurniture(ExtentTest test,String row,String col){    
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.clickOnElement(furniture.More,"More",test);
            String furnitureverify=driverAsst.getText(furniture.checkfurniture, test);
            String Room=ExcelUtils.readdata(filePath,"Sheet1", r, c);
            Assert.assertEquals(furnitureverify,Room);
            test.log(Status.PASS, "'Living Room Furinture' verified");
            LoggerHandler.info("'Living Room Furinture' verified");
        } catch(Error e){
            test.log(Status.FAIL, "'Living Room Furinture' not verified");
            LoggerHandler.error("'Living Room Furinture' not verified");
        }
        driver.navigate().back();
        driverAsst.clickOnElement(furniture.logo,"Website logo",test);
    }
        
    /* created by=Sai Chandu A
     * date=18/04/2024
     * last modified date=18/04/2024
     * purpose=to perform searchbar reseted
     */
    public void resetsearchbar(ExtentTest test){
        try{
            driver.findElement(home.searchBar).clear();
            TakeScreenshot.takeScreenshot("Reset SearchBar");
            test.log(Status.PASS, "Reset SearchBar");
            LoggerHandler.info("Resetted SearchBar");
        } catch(Error e){
            test.log(Status.FAIL, "searchbar not reset");
            LoggerHandler.error("searchbar not reset");
        }
    }
}
