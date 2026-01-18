package pages;

import org.junit.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import uistore.HomepageLocators;
import uistore.ProductDirectoryPageLocators;
import utils.Base;
import utils.ExcelUtils;
import utils.ExtentReporter;
import utils.LoggerHandler;
import utils.WebDriverAssistance;

public class ProductDirectorypage extends Base{

    WebDriverAssistance driverAsst=new WebDriverAssistance();
    HomepageLocators home=new HomepageLocators();
    ProductDirectoryPageLocators prod=new ProductDirectoryPageLocators();
    String filePath=System.getProperty("user.dir")+"/testdata/testdata.xlsx";

    /* created by=Aditya Gupta 
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to hover over buyers module and click on product directory
     */
    public void hoveroverBuyerAndClickProductDir(ExtentTest test){
        try{
            driverAsst.hoverOverElement(home.buyer,test);
            Boolean b = driver.findElement(home.buyer).isDisplayed();
            Assert.assertEquals(b,true);
            test.log(Status.PASS, "Passed, Hover over Buyer module");
        }
        catch (Exception e)
        {
            test.log(Status.FAIL, "Failed, Hover over Buyer module");
            ExtentReporter.attachScreenshotToReport(test, driver, "buyer");
        }
        String testDesc="product directory";
        driverAsst.clickOnElement(home.productDirectory,testDesc,test);
        driverAsst.switchToNewWindow();
    }

    /* created by=Aditya Gupta 
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check machine tools url in buyer module under product directory
     */
    public void clickmachineTools(ExtentTest test,String row,String col){
        try{
            hoveroverBuyerAndClickProductDir(test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.waitForElementToBeVisible(prod.machineTools,20);
            String testDesc="buyer module on homepage";
            driverAsst.clickOnElement(prod.machineTools,testDesc,test);
            driverAsst.switchToNewWindow();
            String currUrl=driver.getCurrentUrl();

            String url=ExcelUtils.readdata(filePath, "Sheet1", r, c); 
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'/Manufacturing-Processing-Machinery-Catalog/Manufacturing-Processing-Machinery.html' is matched");   
            }
            else{
                test.log(Status.FAIL,"'/Manufacturing-Processing-Machinery-Catalog/Manufacturing-Processing-Machinery.html' is not matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "machinery");
            }
        } catch(Exception e){}
    }

    /* created by=Aditya Gupta 
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check engineering and construction url in buyer module under product directory
     */
    public void clickEnggandConst(ExtentTest test,String row,String col){
        try{
            hoveroverBuyerAndClickProductDir(test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String testDesc="engineering and construction on homepage";
            driverAsst.clickOnElement(prod.enggAndConstr,testDesc,test);
            driverAsst.switchToNewWindow();

            String currUrl=driver.getCurrentUrl();
            String url=ExcelUtils.readdata(filePath, "Sheet1", r, c); 
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'/Manufacturing-Processing-Machinery-Catalog/Engineering-Construction-Machinery.html' is matched");   
            }
            else{
                test.log(Status.FAIL,"'/Manufacturing-Processing-Machinery-Catalog/Engineering-Construction-Machinery.html' is not matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "construction");
            }
        } catch(Exception e){}
    }

    /* created by=Aditya Gupta 
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check wood working machinery url in buyer module under product directory
     */
    public void clickWoodWorkingandMachinery(ExtentTest test,String row,String col){
        try{
            hoveroverBuyerAndClickProductDir(test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String testDesc="woodworking machinery on on homepage";
            driverAsst.clickOnElement(prod.woodWorkinMachinery,testDesc,test);
            driverAsst.switchToNewWindow();
            String currUrl=driver.getCurrentUrl();
            String url=ExcelUtils.readdata(filePath, "Sheet1", r, c); 
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'/Manufacturing-Processing-Machinery-Catalog/Woodworking-Machinery.html' is matched");   
            }
            else{
                test.log(Status.FAIL,"'/Manufacturing-Processing-Machinery-Catalog/Woodworking-Machinery.html' is not matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "woodworking");
            }
        } catch(Exception e){}
    }

    /* created by=Aditya Gupta 
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check plastic machinery url in buyer module under product directory
     */
    public void clickPlasticMachinery(ExtentTest test,String row,String col){
        try{
            hoveroverBuyerAndClickProductDir(test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String testDesc="plastic machinery on homepage";
            driverAsst.clickOnElement(prod.plasticMachinery,testDesc,test);
            driverAsst.switchToNewWindow();
            String currUrl=driver.getCurrentUrl();
            String url=ExcelUtils.readdata(filePath, "Sheet1", r, c); 
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'/Manufacturing-Processing-Machinery-Catalog/Plastic-Machinery.html' is matched");   
            }
            else{
                test.log(Status.FAIL,"'/Manufacturing-Processing-Machinery-Catalog/Plastic-Machinery.html' is matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "palstic");
            }
        } catch(Exception e){}
    }

    /* created by=Aditya Gupta 
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check metallic process machinery url in buyer module under product directory
     */
    public void clickMettalicProcessMachinery(ExtentTest test,String row,String col){
        try{
            hoveroverBuyerAndClickProductDir(test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String testDesc="metallic processing machinery on homepage";
            driverAsst.clickOnElement(prod.metallicProcessingMachinery,testDesc,test);
            driverAsst.switchToNewWindow();
            String currUrl=driver.getCurrentUrl();
            String url=ExcelUtils.readdata(filePath, "Sheet1", r, c); 
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'Metallic-Processing-Machinery' is matched");   
            }
            else{
                test.log(Status.FAIL,"'/Manufacturing-Processing-Machinery-Catalog/Metallic-Processing-Machinery.html'");
                ExtentReporter.attachScreenshotToReport(test,driver,"metallic");
            }
        } catch(Exception e){}
    }

    /* created by=Aditya Gupta 
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check mould url in buyer module under product directory
     */
    public void clickMould(ExtentTest test,String row,String col){
        try{
            hoveroverBuyerAndClickProductDir(test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String testDesc="mould on homepage";
            driverAsst.clickOnElement(prod.mould, testDesc, test);
            driverAsst.switchToNewWindow();
            String currUrl=driver.getCurrentUrl();
            String url=ExcelUtils.readdata(filePath, "Sheet1", r, c); 
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'/Manufacturing-Processing-Machinery-Catalog/Mould.html' is matched");   
            }
            else{
                test.log(Status.FAIL,"'/Manufacturing-Processing-Machinery-Catalog/Mould.html' is not matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "mould");
            }
        } catch(Exception e){}
    }

    /* created by=Aditya Gupta 
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check laser url in buyer module under product directory
     */
    public void clickLaser(ExtentTest test,String row,String col){
        try{
            hoveroverBuyerAndClickProductDir(test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String testDesc="laser on homepage";
            driverAsst.clickOnElement(prod.laser,testDesc,test);
            driverAsst.switchToNewWindow();
            String currUrl=driver.getCurrentUrl();
            String url=ExcelUtils.readdata(filePath, "Sheet1", r, c); 
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'/Manufacturing-Processing-Machinery-Catalog/Laser-Equipment.html' is matched");   
            }
            else{
                test.log(Status.FAIL,"'/Manufacturing-Processing-Machinery-Catalog/Laser-Equipment.html' is not matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "laser");
            }
        } catch(Exception e){}
    }

    /* created by=Aditya Gupta 
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check casting and foreign url in buyer module under product directory
     */
    public void clickCastingndForeign(ExtentTest test,String row,String col){
        try{
            hoveroverBuyerAndClickProductDir(test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String testDesc="casting and foreign on homepage";
            driverAsst.clickOnElement(prod.castingAndForeign,testDesc,test);
            driverAsst.switchToNewWindow();
            String currUrl=driver.getCurrentUrl();
            String url=ExcelUtils.readdata(filePath, "Sheet1", r, c); 
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'/Manufacturing-Processing-Machinery-Catalog/Casting-Forging.html' is matched");   
            }
            else{
                test.log(Status.FAIL,"/'Manufacturing-Processing-Machinery-Catalog/Casting-Forging.html' is not matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "forging");
            }
        } catch(Exception e){}
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check agriculture url in buyer module under product directory
     */
    public void clickAgricultural(ExtentTest test,String row,String col){
        try{
            hoveroverBuyerAndClickProductDir(test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String testDesc="agricultural machinery on homepage";
            driverAsst.clickOnElement(prod.agriculturalMachinery,testDesc,test);
            driverAsst.switchToNewWindow();
            String currUrl=driver.getCurrentUrl();
            String url=ExcelUtils.readdata(filePath, "Sheet1", r, c); 
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'/Manufacturing-Processing-Machinery-Catalog/Agricultural-Machinery.html' is matched");   
            }
            else{
                test.log(Status.FAIL,"'/Manufacturing-Processing-Machinery-Catalog/Agricultural-Machinery.html' is not matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "agriculture");
            }
        } catch(Exception e){}
    } 

    public void backButton(ExtentTest test){
        String testDesc = "back button";
        driverAsst.clickOnElement(prod.backbutton,testDesc,test);
    }

    public void newUserandVerify(ExtentTest test,String row, String column){
        try{
            int r = Integer.parseInt(row);
            int c = Integer.parseInt(column);
            driverAsst.hoverOverElement(home.buyer,test);
            String testDesc = "New User Guide";
            driverAsst.clickOnElement(home.newusrguide, testDesc, test);
        
            String expected = ExcelUtils.readdata(filePath,"Sheet1",r, c);
            String actual = driverAsst.getText(home.newusrguide, test);
            try {
                Assert.assertEquals(actual, expected);
                test.log(Status.PASS,"clicked on New User Guide");
            } catch (Exception e) {
                test.log(Status.FAIL,"Unable to click on New User Guide");
                ExtentReporter.attachScreenshotToReport(test, driver, "new user");
            }
            driverAsst.switchToNewWindow();
            driverAsst.waitForElementToBeVisible(home.newusrguide,5);
            LoggerHandler.info("Hovering on buyer and clicking on New User Guide");
        } catch(Exception e){
            LoggerHandler.error("Buyer module is unable to access by user");
        }   
    } 
    
    public void newUserPage(ExtentTest test,String row,String column){
        try{
            int r = Integer.parseInt(row);
            int c = Integer.parseInt(column);

            String currUrl = driver.getCurrentUrl();
            String url = ExcelUtils.readdata(filePath,"Sheet1", r, c);
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'how-to-source-products-on-made-in-china-com' text matched");
            }
            else{
                test.log(Status.FAIL,"'how-to-source-products-on-made-in-china-com' text not matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "new user page");
            }
            driverAsst.getText(prod.page,test);
            LoggerHandler.info("Verify the url of current page");
        } catch(Exception e){
            LoggerHandler.error("Url is not verified");
        }
        driver.navigate().back();
    }
    /* created by= B V S Manognaa
     * date= 16-05-24
     * last modified by= 18-05-25
     * purpose= To verify buyer module performs hover and click on New User Guide
     */

    public void auditSupply(ExtentTest test,String row,String column){
        try{
            int r = Integer.parseInt(row);
            int c = Integer.parseInt(column);
            driverAsst.hoverOverElement(home.buyer,test);
            String testDesc = "Audited Suppliers Report";
            driverAsst.clickOnElement(prod.auditsupply, testDesc, test);
            
            String currText = "Audited Suppliers Reports";
            String text = ExcelUtils.readdata(filePath,"Sheet1", r, c);
            if (currText.contains(text)) {
                test.log(Status.PASS,"clicked on Audited Suppliers Report");
            } else {
                test.log(Status.FAIL,"Unable to click on Audited Suppliers Report");
                ExtentReporter.attachScreenshotToReport(test, driver, "audit supply");
            }
            driverAsst.switchToNewWindow();
            driverAsst.waitForElementToBeVisible(prod.auditsupply,5);
            LoggerHandler.info("Hovering on buyer and clicking on Audited Suppliers Report");
        } catch(Exception e){
            LoggerHandler.error("Buyer module is unable to access by user");
        }    
    }
    
    public void auditSupplyPage(ExtentTest test, String row, String column){
        try{
            int r = Integer.parseInt(row);
            int c = Integer.parseInt(column);
            String currUrl = driver.getCurrentUrl();
            String url = ExcelUtils.readdata(filePath,"Sheet1", r,c);
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'audited-suppliers' text matched");
            }
            else{
                test.log(Status.FAIL,"'audited-suppliers' text not matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "audit supply page");
            }
            //driverAsst.clickOnElement(test7.backbutton, testDesc, test);
            driverAsst.getText(prod.verifyTitle, test);
            driverAsst.getText(prod.verifycontent, test);
            LoggerHandler.info("Verify the url of current page");
        } catch(Exception e){
            LoggerHandler.error("Url is not verified");
        }
        driver.navigate().back();
    }
    /* created by= B V S Manognaa
     * date= 16-05-24
     * last modified by= 18-05-25
     * purpose= To verify buyer module performs hover and click on Audited Suppliers Report
     */

    public void meetSupplier(ExtentTest test,String row,String column){
        try{
            int r = Integer.parseInt(row);
            int c = Integer.parseInt(column);
            driverAsst.hoverOverElement(home.buyer,test);
            String testDesc = "Meet Suppliers";
            driverAsst.clickOnElement(prod.meetsupplier, testDesc, test);
            
            String text = ExcelUtils.readdata(filePath,"Sheet1", r, c);
            String currText = "Meet Suppliers";
            if(currText.contains(text)) {
                test.log(Status.PASS,"clicked on Meet Suppliers");
            } else {
            test.log(Status.FAIL,"Unable to click on Meet Suppliers");
            ExtentReporter.attachScreenshotToReport(test, driver, "meet supplier");
            }
            driverAsst.switchToNewWindow();
            driverAsst.waitForElementToBeVisible(prod.meetsupplier,5);
            LoggerHandler.info("Hovering on buyer and clicking on Meet Suppliers");
        } catch(Exception e){
            LoggerHandler.error("Buyer module is unable to access by user");
        }    
    }  

    /* created by= B V S Manognaa
     * date= 16-05-24
     * last modified by= 18-05-25
     * purpose= To verify buyer module performs hover and click on Meet Supplier
     */
    public void meetSupplyPage(ExtentTest test, String row, String column){
        try{
            int r = Integer.parseInt(row);
            int c = Integer.parseInt(column);
            String currUrl = driver.getCurrentUrl();
            String url = ExcelUtils.readdata(filePath,"Sheet1", r, c);
            if(currUrl.contains(url)){
                test.log(Status.PASS,"'private-sourcing-meetings' text matched");
            }
            else{
                test.log(Status.FAIL,"'private-sourcing-meetings' text not matched");
                ExtentReporter.attachScreenshotToReport(test, driver, "meet supplier page");
            }
                //driverAsst.backButton(test);
            LoggerHandler.info("Verify the url of current page");
        } catch(Exception e){
            LoggerHandler.error("Url is not verified");
        }
        driver.navigate().back();    
    }
}
