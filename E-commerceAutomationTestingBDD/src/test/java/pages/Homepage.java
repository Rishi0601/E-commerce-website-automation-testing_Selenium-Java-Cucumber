package pages;

import org.junit.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import exceptions.HomepageException;
import uistore.HomepageLocators;
import uistore.LEDLightsPageLocators;
import uistore.LanguagepageAfterJoinInLocators;
import uistore.ProductDirectoryPageLocators;
import uistore.SignInPageLocators;
import utils.ExcelUtils;
import utils.ExtentReporter;
import utils.LoggerHandler;
import utils.TakeScreenshot;
import utils.Base;
import utils.WebDriverAssistance;

public class Homepage extends Base{

    WebDriverAssistance driverAsst= new WebDriverAssistance();
    HomepageLocators home=new HomepageLocators();
    LanguagepageAfterJoinInLocators lang=new LanguagepageAfterJoinInLocators();
    SignInPageLocators signin=new SignInPageLocators();
    LEDLightsPageLocators led=new LEDLightsPageLocators();
    ProductDirectoryPageLocators prod=new ProductDirectoryPageLocators();

    String filePath=System.getProperty("user.dir")+"/testdata/testdata.xlsx";

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to navigate to led tube in categories
     */
    public void clickOnSignIn(ExtentTest test){
        driverAsst.clickOnElement(home.hoverOverSignInJoinIn, "Sign In", test);
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to navigate to led tube in categories
     */
    public void searchElectronics(ExtentTest test, String row, String col){
        int r=Integer.parseInt(row);
        int c=Integer.parseInt(col);
        String val = ExcelUtils.readdata(filePath,"Sheet1",r,c);
        String testDesforSearchbar="searchbar";
        driverAsst.clickOnElement(home.searchBar,testDesforSearchbar,test);
        String testDesforSearch="search";
        driverAsst.sendKeys(home.searchBar, val, testDesforSearch, test);
        String testDesSearchBtn="search button";
        driverAsst.clickOnElement(home.searchButton,testDesSearchBtn,test);
    }

    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to check the search results contains keyword
     */
    public void searchLEDLights(ExtentTest test, String row, String col){
        int r=Integer.parseInt(row);
        int c=Integer.parseInt(col);
        String val = ExcelUtils.readdata(filePath,"Sheet1",r,c);
        String testDescSearchbar="search bar";
        driverAsst.clickOnElement(home.searchBar,testDescSearchbar,test);
        driverAsst.sendKeys(home.searchBar,val,testDescSearchbar,test);
        String testDescSearchBtn="search button";
        driverAsst.javascriptClick(home.searchButton,testDescSearchBtn,test);
    }

    /* created by=Sai Chandu A
     * date=18/04/2024
     * last modified date=18/04/2024
     * purpose=to perform verification of logo
     */
    public void searchingWires(ExtentTest test,String row ,String col){
        driverAsst.waitForElementToBeVisible(home.searchBar, 10);
        int r=Integer.parseInt(row);
        int c=Integer.parseInt(col);
        driverAsst.clickOnElement(home.searchBar,"Search Bar",test);
        try{
            String wires= ExcelUtils.readdata(filePath,"Sheet1", r, c);
            driverAsst.sendKeys(home.searchBar,wires,"wires", test);
            test.log(Status.PASS,"searching wires");
        } catch(Exception e){
            test.log(Status.FAIL,"verification of keyword wires not done");
            LoggerHandler.error("searching wires not completed");
        }
        driverAsst.clickOnElement(home.searchButton,"Search button", test);
    }
    
    /* created by=Rishiraj Basu
     * date=16/04/2024
     * last modified date=17/04/2024
     * purpose=to navigate to led tube in categories
     */
    public void verifyWebsiteLogo(ExtentTest test){
        try{
            driverAsst.waitForElementToBeVisible(home.madeInChinaLogo,20);
            Boolean display=driver.findElement(home.madeInChinaLogo).isDisplayed();
            try{
                Assert.assertEquals(display, true);
                test.log(Status.PASS,"MADE IN CHINA logo is present");
            } catch(Error e){
                test.log(Status.FAIL,"MADE IN CHINA logo is not present");
            }
        } catch(Exception e){}
    }

    public void searchSpices(ExtentTest test,String row, String col){
        int r=Integer.parseInt(row);
        int c=Integer.parseInt(col);
        String val=ExcelUtils.readdata(filePath, "Sheet1", r, c);
        String testDescSearchBox="search Box";
        driverAsst.clickOnElement(home.searchBar,testDescSearchBox,test );
        driverAsst.sendKeys(home.searchBar, val, testDescSearchBox,test);
        String testDescSearchBtn="search Icon";
        driverAsst.clickOnElement(home.searchButton,testDescSearchBtn,test);
    }

    public void verifySignIn(ExtentTest test,String row,String col){
        try{
            String actual=driverAsst.getText(home.hoverOverSignInJoinIn,test);
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            try{
                Assert.assertEquals(actual, expected);
                test.log(Status.PASS, "'Sign in/Join' is present");
                test.log(Status.PASS,"'Sign in/Join' button is working ");
            } catch(Error e){
                test.log(Status.FAIL, "'Sign in/Join' is not present");
                test.log(Status.FAIL,"'Sign in/Join' button is not working ");
            } 
        } catch(Exception e){}
    }

    public void navigateBackToHome(){
      driver.navigate().to("https://www.made-in-china.com/");
    }

    public void clickOnFurnitureAndVerifyPage(ExtentTest test,String row,String col){
        try{
            String testDesc="furniture";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.clickOnElement(home.furniture,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual=  driverAsst.getText(home.verifyFurniturePage,test);
            try{
                Assert.assertEquals(actual, expected);
                test.log(Status.PASS,"'Furniture' keyword is verified");
            }catch(Error e){
                test.log(Status.FAIL,"'Furniture' keyword is not verified");
            }
            navigateBackToHome();
        
        } catch(Exception e){}
    }

    public void clickOnApparalAndVerify(ExtentTest test,String row,String col){
        try{
            String testDesc="Appral and Clothing";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.apparelAndClothing,test);
            driverAsst.clickOnElement(home.apparelAndClothing,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual=  driverAsst.getText(home.verifyApparelPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"Apparal & Clothing is verified");
            } catch (Error e) {
                test.log(Status.FAIL,"Apparal & Clothin is not verified");
            }
             navigateBackToHome();
        } catch(Exception e){}
    }

    public void clickOnAutoParts(ExtentTest test,String row,String col){
        try{
            String testDesc="Auto Parts";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.autoPartsAndAccessories,test);
            driverAsst.clickOnElement(home.autoPartsAndAccessories,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual= driverAsst.getText(home.verifyAutoPartsPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"Auto Parts & Accessories is verified");
            } catch (Error e) {
                test.log(Status.FAIL,"Auto Parts & Accessories is not verified");
            }
            navigateBackToHome();
        } catch(Exception e){}
    }

    public void clickOnBags(ExtentTest test,String row,String col) {
        try{
            String testDesc="Bags";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.bagsCases,test);
            driverAsst.clickOnElement(home.bagsCases,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual= driverAsst.getText(home.verifyBagsPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"Bags Cases is verified");
            } catch (Error e) {
                test.log(Status.FAIL,"Bags Cases is not verified");
            }
        } catch(Exception e){}
        navigateBackToHome();
    }


    public void clickOnComputerProducts(ExtentTest test,String row,String col){
        try{
            String testDesc="computer products";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.computerProducts,test);
            driverAsst.clickOnElement(home.computerProducts,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual= driverAsst.getText(home.verifyComputerPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"Computer Products is verified");
            } catch (Error e) {
                test.log(Status.FAIL,"Computer electronics is not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "computer_electronics");
            }
            navigateBackToHome();
        } catch(Exception e){}
    }


    public void clickOnConsumerElectronics(ExtentTest test,String row,String col){
        try{
            String testDesc="consumer electronics";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.consumerElectronics,test);
            driverAsst.wait(2);
            driverAsst.wait(2);
            driverAsst.wait(2);
            driverAsst.clickOnElement(home.consumerElectronics,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual= driverAsst.getText(home.verifyConsumerPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"Consumer electronics is verified");
            } catch (Error e) {
                test.log(Status.FAIL,"Consumer electronics is not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "consumer_electrnocis");
            }
            navigateBackToHome();
        } catch(Exception e){}
    }


    public void clickOnElectricalEquipment(ExtentTest test,String row,String col){
        try{
            String testDesc="Click on Electrical Equipment working";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.electricalEquipment,test);
            driverAsst.clickOnElement(home.electricalEquipment,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual=  driverAsst.getText(home.verifyElectricalPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"Electrical Equipment is verified");
            } catch (Error e) {
                test.log(Status.FAIL,"Electrical Equipment is not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "electrical_equipment");
            }
        navigateBackToHome();
        } catch(Exception e){}
    }

    public void clickOnElectronicComponent(ExtentTest test,String row,String col){
        try{
            String testDesc="Click on Electronic Component working";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.electronicComponent,test);
            driverAsst.clickOnElement(home.electronicComponent,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual=  driverAsst.getText(home.verifyElectronicPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"clicked on Electronic Component");
            } catch (Error e) {
                test.log(Status.FAIL,"Unable to click on Electronic Component ");
                ExtentReporter.attachScreenshotToReport(test, driver, "electronic_component");
            }
            navigateBackToHome();
        } catch(Exception e){}
    }

    public void clickOnGiftsCrafts(ExtentTest test,String row,String col) {
        try{
            String testDesc="Click on Girft Crafts working";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.giftsCrafts,test);
            driverAsst.clickOnElement(home.giftsCrafts,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual=  driverAsst.getText(home.verifyGiftsPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"clicked on Gifts Crafts & Collectibles");
            } catch (Error e) {
                test.log(Status.FAIL,"Unable to click on Gifts Crafts & Collectibles");
                ExtentReporter.attachScreenshotToReport(test, driver, "gifts");
            }
            navigateBackToHome();
        } catch(Exception e){}
    }



    public void clickOnMotorCyclesAndScooters(ExtentTest test,String row,String col){
        try{
            String testDesc="Motorcycles and Scooters";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.motorcycles,test);
            driverAsst.clickOnElement(home.motorcycles,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual=  driverAsst.getText(home.verifyMotorcyclesPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"MotorCycles And Scooters is verified");
            } catch (Error e) {
                test.log(Status.FAIL,"MotorCycles And Scooters is not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "motorcycles");
            }
            navigateBackToHome();
        } catch(Exception e){}

    }

    
    public void clickOnSealingPackaging(ExtentTest test,String row,String col){
        try{
            String testDesc="Sealing Packages";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.sealing,test);
            driverAsst.clickOnElement(home.sealing,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual= driverAsst.getText(home.verifySealingPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"Sealing Packaging is verified");
            } catch (Error e) {
                test.log(Status.FAIL,"Sealing Packaging is not");
                ExtentReporter.attachScreenshotToReport(test, driver, "sealing");
            }
            navigateBackToHome();
        } catch(Exception e){}
    }

    public void clickOnBuildingMaterials(ExtentTest test,String row,String col){
        try{
            String testDesc="Building Materials";
            int r=Integer.parseInt(row);
            int c=Integer.parseInt(col);
            driverAsst.javascriptScroll(home.buildingMaterials,test);
            driverAsst.wait(2);
            driverAsst.wait(2);
            driverAsst.wait(2);
            driverAsst.clickOnElement(home.buildingMaterials,testDesc,test);
            driverAsst.switchToNewWindow();
            String expected=ExcelUtils.readdata(filePath, "Sheet1", r, c);
            String actual= driverAsst.getText(home.verifyBuildingPage,test);
            try {
            Assert.assertEquals(actual, expected);
            test.log(Status.PASS,"Building Materials is verified");
            } catch (Error e) {
                test.log(Status.FAIL,"Building Materials not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "building");
            }
            navigateBackToHome();
        } catch(Exception e){}
    }    

    public void clickonManufacturing(ExtentTest test){
        String testDesc = "Manufacturing & Processing Machinery";
        driverAsst.clickOnElement(prod.manufacturingAndProcessing,testDesc, test);
        String str=driverAsst.getText(prod.text, test);
        System.out.println(str);
        try{
        Assert.assertEquals(str, "Manufacturing & Processing Machinery");
        test.log(Status.PASS, "Manufacturing & Processing Machinery is matched");
        }
        catch(Exception e){
            test.log(Status.FAIL,"Manufacturing & Processing Machinery is not Matched");
        }
        driver.navigate().back();
    }

    public void clickConsumerEle(ExtentTest test){
        String testDesc = "Consumer Electronics";
        driverAsst.clickOnElement(prod.consumerEle, testDesc, test);
        String str=driverAsst.getText(prod.text, test);
        try{
        Assert.assertEquals(str, "Consumer Electronics");
        test.log(Status.PASS, "Consumer Electronics is Matched");
        }
        catch(Exception e){
            test.log(Status.FAIL,"Consumer Electronics not Matched");
        }
        driver.navigate().back();
    }

    public void clickIndustrial(ExtentTest test){
        String testDesc = "Industrial Equipment & Components";
        driverAsst.clickOnElement(prod.industrialEquip, testDesc, test);
        String str=driverAsst.getText(prod.text, test);
        try{
        Assert.assertEquals(str, "Industrial Equipment & Components");
        test.log(Status.PASS, "Industrial Equipment & Components is Matched");
        }
        catch(Exception e){
            test.log(Status.FAIL,"Industrial Equipment & Components is not Matched");
        }
        driver.navigate().back();
    }

    public void clickElectrical(ExtentTest test){
        String testDesc = "Electrical Electronics";
        driverAsst.clickOnElement(prod.electricalAndElectronics, testDesc, test);
        String str=driverAsst.getText(prod.text, test);
        try{
        Assert.assertEquals(str, "Electrical & Electronics");
        test.log(Status.PASS, "Electrical & Electronics is Matched");
        }
        catch(Exception e){
            test.log(Status.FAIL,"Electrical & Electronics not Matched");
        }
        driver.navigate().back();
    }

    public void clickConstruction(ExtentTest test){
        String testDesc = "Construction & Decoration";
        driverAsst.clickOnElement(prod.constructionDecoration, testDesc, test);
        String str=driverAsst.getText(prod.text, test);
        try{
        Assert.assertEquals(str, "Construction & Decoration");
        test.log(Status.PASS, "Construction & Decoration is Matched");
        }
        catch(Exception e){
            test.log(Status.FAIL,"Construction & Decoration is not Matched");
        }
        driver.navigate().back();
    }

    public void clickLightIndustry(ExtentTest test){
        String testDesc = "Light Industry & Daily Use";
        driverAsst.clickOnElement(prod.lightIndustry, testDesc, test);
        String str=driverAsst.getText(prod.text, test);
        try{
        Assert.assertEquals(str, "Light Industry & Daily Use");
        test.log(Status.PASS, "Light Industry & Daily Use is Matched");
        }
        catch(Exception e){
            test.log(Status.FAIL,"Light Industry & Daily Use is not Matched");
        }
        driver.navigate().back();
    }
    public void clickAutoMotorCycle(ExtentTest test){
        String testDesc = "Auto, Motorcycle parts & Accessories";
        driverAsst.clickOnElement(prod.autoMotorcycle, testDesc, test);
        String str=driverAsst.getText(prod.text, test);
        try{
        Assert.assertEquals(str, "Auto, Motorcycle Parts & Accessories");
        test.log(Status.PASS, "Auto, Motorcycle Parts & Accessories Matched");
        }
        catch(Exception e){
            test.log(Status.FAIL,"Auto, Motorcycle Parts & Accessories is not Matched");
        }
        driver.navigate().back();
    }
    public void clickApparelAccessorices(ExtentTest test){
        String testDesc = "Apparel & Accessories";
        driverAsst.clickOnElement(prod.apparelAccessories, testDesc, test);
        String str=driverAsst.getText(prod.text, test);
        try{
        Assert.assertEquals(str, "Apparel & Accessories");
        test.log(Status.PASS, "Apparel & Accessories is Matched");
        }
        catch(Exception e){
            test.log(Status.FAIL,"Apparel & Accessories is not Matched");
        }
        driver.navigate().back();
    }
    public void clickLightandLightinig(ExtentTest test){
        String testDesc = "Lights & Lighting";
        driverAsst.clickOnElement(prod.lightsAndLighting, testDesc, test);
        String str=driverAsst.getText(prod.text, test);
        try{
            Assert.assertEquals(str, "Lights & Lighting");
            test.log(Status.PASS, "Lights & Lighting is Matched");
        }
        catch(Exception e){
            test.log(Status.FAIL,"Lights & Lighting is not Matched");
        }
        TakeScreenshot.takeScreenshot("lights");
        driver.navigate().back();
    }
    public void clickSportingGood(ExtentTest test){
        String testDesc = "Sporting goods & Recreation";
        driverAsst.clickOnElement(prod.sportingGoods, testDesc, test);
        String str=driverAsst.getText(prod.text, test);
        try{
            Assert.assertEquals(str, "Sporting Goods & Recreation");
            test.log(Status.PASS, "Sporting Goods & Recreation is matched");
        }
        catch(Exception e){
            test.log(Status.FAIL,"Sporting Goods & Recreation is not Matched");
        }
        TakeScreenshot.takeScreenshot("sports");
        driver.navigate().back();
    }

    /* created by=Rishiraj Basu
     * date=18/04/2024
     * last modified date=18/04/2024
     * purpose=to perform search on empty searchbox
     */
    public void navigationToLedTube(ExtentTest test){
        try{
            String val=ExcelUtils.readdata(filePath,"Sheet1",5,8);
            driverAsst.hoverOverElement(led.lights,test);
            driverAsst.hoverOverElement(led.ledTube,test);
            String testDescLedTube="LED Tube";
            driverAsst.clickOnElement(led.ledTube,testDescLedTube,test);
            String txt=driverAsst.getText(led.verifyledkeyword,test);
            try{
                Assert.assertEquals(txt,val);
                test.log(Status.PASS, "'LED Tube' verified");
            } catch(Error e){
                test.log(Status.FAIL, "'LED Tube' not verified");
                ExtentReporter.attachScreenshotToReport(test, driver, "led tube");
            }
            String testDescLedLightTube="LED light tube";
            driverAsst.clickOnElement(led.ledlightTube,testDescLedLightTube,test);
        } catch(Exception e){}
    }

    /* created by=Abhishek Kumar Singh
     * date=16/04/2024
     * last modified date=18/04/2024
     * purpose=to perform search spices in searchbox
     */
    public void searchSpices(ExtentTest test){
        String val=ExcelUtils.readdata(filePath, "Sheet1", 2, 0);
        String testDescSearchBox="search Box";
        driverAsst.clickOnElement(home.searchBar,testDescSearchBox,test );
        driverAsst.sendKeys(home.searchBar, val, testDescSearchBox,test);
        String testDescSearchBtn="search Icon";
        driverAsst.clickOnElement(home.searchButton,testDescSearchBtn,test);
    }

    /* created by=Rishiraj Basu
     * date=18/04/2024
     * last modified date=18/04/2024
     * purpose=to perform search on empty searchbox
     */
    public void checkAlertonEmptySearch(ExtentTest test){
        try{
            driverAsst.clickOnElement(home.searchBar, "searchbar", test);
            driverAsst.clickOnElement(home.searchButton, "search button", test);
            driverAsst.switchToAlert(test);
            throw new HomepageException();
        } catch(HomepageException e){
        }
    }
}
