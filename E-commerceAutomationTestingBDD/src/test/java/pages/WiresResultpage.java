package pages;

import org.junit.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.HomepageLocators;
import uistore.WiresResultsPageLocators;
import utils.Base;
import utils.ExcelUtils;
import utils.LoggerHandler;
import utils.WebDriverAssistance;

public class WiresResultpage extends Base{

    WebDriverAssistance driverAsst=new WebDriverAssistance();
    WiresResultsPageLocators wires=new WiresResultsPageLocators();
    HomepageLocators home=new HomepageLocators();
    String filePath=System.getProperty("user.dir")+"/testdata/testdata.xlsx";


    /* created by=Sai Chandu A
    * date=18/04/2024
    * last modified date=18/04/2024
    * purpose=to perform verification of wires
    */
    public void verifywires(ExtentTest test ,String row,String col){
        try{
            String text2=driverAsst.getText(wires.wires, test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String verifywires=ExcelUtils.readdata(filePath,"Sheet1", r, c);
            Assert.assertEquals(text2,verifywires );
            test.log(Status.PASS,"verification of keyword wires done");
            LoggerHandler.info("verifed of keyword wires");
        } catch(Error e){
            test.log(Status.FAIL,"verification of keyword wires not done");
            LoggerHandler.error("wires not verified");
        }
    }
       
    /* created by=Sai Chandu A
     * date=18/04/2024
     * last modified date=18/04/2024
     * purpose=to perform clickingPagination
     */
    public void clickingPagination(ExtentTest test){
        driverAsst.clickOnElement(wires.pagination2,"Page 2", test);
        driverAsst.clickOnElement(wires.pagination1,"Page 1", test);
    }

    /* created by=Sai Chandu A
     * date=18/04/2024
     * last modified date=18/04/2024
     * purpose=to perform verifypagiation
     */
    public void verifyPagination(ExtentTest test,String row,String col){
        String pagination=driverAsst.getText(wires.pagination2, test);
         
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String pageNo=ExcelUtils.readdata(filePath,"Sheet1", r, c);
            Assert.assertEquals(pagination,pageNo);
            test.log(Status.PASS,"verification of pagination done");
            LoggerHandler.info("pagination verifed");
        } catch(Error e){
            test.log(Status.FAIL, "verification of pagination not done");
            LoggerHandler.error("pagination not verified");
        }
    }
      
    /* created by=Sai Chandu A
     * date=18/04/2024
     * last modified date=18/04/2024
     * purpose=to perform clicking on the First Product
     */
    public void clickingFirstProduct(ExtentTest test,String row,String col,String row1,String col1){
        String windowHandle = driver.getWindowHandle();
        driverAsst.waitForElementToBeVisible(wires.firstProductLink, 10);
        driverAsst.javascriptScroll(wires.header,test);
        driverAsst.clickOnElement(wires.firstProductLink,"First Product", test);
        driverAsst.switchToNewWindow();
        
        try{
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String supplierName=ExcelUtils.readdata(filePath,"Sheet1", r, c);
            String supplierDesignation=ExcelUtils.readdata(filePath,"Sheet1", r, c);
            String actualSupplierName=driverAsst.getText(wires.supplierName, test);
            String actualSupplierDesgn=driverAsst.getText(wires.supplierDesignation, test);
            if((actualSupplierName.trim()).contains(supplierName.trim())){
                Assert.assertEquals(actualSupplierName+actualSupplierDesgn,supplierName+supplierDesignation);
                test.log(Status.PASS,"supplier information verified");
             
            } else {
                test.log(Status.FAIL, "supplier information not verified");  
            }
        }
        catch(Error e){
        }
        driver.switchTo().window(windowHandle);  
    }
}
