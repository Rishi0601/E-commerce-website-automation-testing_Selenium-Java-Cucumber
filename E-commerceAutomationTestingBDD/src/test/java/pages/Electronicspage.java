package pages;

import org.junit.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.ElectronicsPageLocators;
import uistore.HomepageLocators;
import uistore.LEDLightsPageLocators;
import utils.Base;
import utils.ExcelUtils;
import utils.ExtentReporter;
import utils.TakeScreenshot;
import utils.WebDriverAssistance;

public class Electronicspage extends Base{
    
    WebDriverAssistance driverAsst= new WebDriverAssistance();
    HomepageLocators home=new HomepageLocators();
    LEDLightsPageLocators led=new LEDLightsPageLocators();
    ElectronicsPageLocators electronics=new ElectronicsPageLocators();
    String filePath=System.getProperty("user.dir")+"/testdata/testdata.xlsx";

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check the search results contains keyword
     */
    public void searchLEDLights(ExtentTest test, String row, String col){
        int r=Integer.parseInt(row);
        int c=Integer.parseInt(col);
        String val = ExcelUtils.readdata(filePath,"Sheet1",r,c);
        String testDescSearchBar="search bar";
        driverAsst.clickOnElement(home.searchBar,testDescSearchBar,test);
        driverAsst.sendKeys(home.searchBar,val,testDescSearchBar,test);
        String testDescSearchBtn="search button";
        driverAsst.javascriptClick(home.searchButton,testDescSearchBtn,test);
    }
    
    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=verify electronics label after searching the electonics in the search bar
     */
    public void verifyElectronicsLabel(ExtentTest test, String row, String col){ 
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String expected = ExcelUtils.readdata(filePath,"Sheet1",r,c);           
            driverAsst.waitForElementToBeVisible(electronics.electronicsLabel, 15);
            String actual=driverAsst.getText(electronics.electronicsLabel,test);
            try{
                Assert.assertEquals(actual, expected);
                test.log(Status.PASS,"electronics is searched");
                test.log(Status.PASS,"'electronics' keyword is present");
            } catch(Error e){
                test.log(Status.FAIL,"electronics is not searched");
                test.log(Status.FAIL,"'electronics' keyword is not present");
                ExtentReporter.attachScreenshotToReport(test, driver, "electronics");
            }
        }
        catch(Exception e){}
    } 

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=verify consumer electronics label after selecting the filter
     */
    public void chooseFilters(ExtentTest test){
        String testDesforSupplierList="Supplier List";
        driverAsst.clickOnElement(electronics.supplierList,testDesforSupplierList,test);
        driverAsst.waitForElementToBeVisible(electronics.consumerElectronics, 15);
        String testDesforCompElectronics="Consumer electronics";
        driverAsst.clickOnElement(electronics.consumerElectronics,testDesforCompElectronics,test);
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=verify consumer electronics label after selecting the filter
     */
    public void verifyConsumerElectronics(ExtentTest test, String row, String col){
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String expected = ExcelUtils.readdata(filePath,"Sheet1",r,c);   
            driverAsst.waitForElementToBeVisible(electronics.consumerElectronicsLabel,15);
            String actual=driverAsst.getText(electronics.consumerElectronicsLabel,test);
            try{
                Assert.assertEquals(actual,expected);
                test.log(Status.PASS,"'Consumer Electronics' is verified");
            } catch(Error e){
                test.log(Status.FAIL,"'Consumer Electronics' is not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "consumeelec");
            }
        }
        catch(Exception e){}
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=verify iso9000 label after selecting the filter
     */
    public void verifyISO(ExtentTest test, String row, String col){
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String expected = ExcelUtils.readdata(filePath,"Sheet1",r,c);  
            String testDescISO="ISO 9000";
            driverAsst.waitForElementToBeVisible(electronics.iso9000,15);
            driverAsst.clickOnElement(electronics.iso9000,testDescISO,test);
            String actual=driverAsst.getText(electronics.isoLabel,test);
            try{
                Assert.assertEquals(actual, expected);
                test.log(Status.PASS,"'ISO 9000' is verified");
            } catch(Error e){
                test.log(Status.FAIL,"'ISO 9000' is not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "iso 9000");
            }        
        } catch(Exception e){}
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=verify iso9000 label after selecting the filter
     */
    public void verifyDiamondMemberCheckbox(ExtentTest test){
        try{
            driverAsst.javascriptScroll(electronics.memberType, test);
            driverAsst.waitForElementToBeVisible(electronics.diamondMemberCheckbox,10);
            
            try{
                driverAsst.clickOnElement(electronics.diamondMemberCheckbox, "Diamond Member", test);
                driverAsst.waitForElementToBeVisible(electronics.firstComp,10);
                driverAsst.javascriptScroll(electronics.diamondMember, test);
                Boolean isChecked=driver.findElement(electronics.diamondMemberCheckbox).isEnabled();
                Assert.assertEquals(isChecked,true);
                test.log(Status.PASS,"Check happened");
            } catch(Error e){
                test.log(Status.FAIL,"Check has not happened");
                ExtentReporter.attachScreenshotToReport(test, driver, "check_fail");
            }
            TakeScreenshot.takeScreenshot("diamond member");
        } catch(Exception e){
            ExtentReporter.attachScreenshotToReport(test, driver, "check_fail");
        }
    }
}