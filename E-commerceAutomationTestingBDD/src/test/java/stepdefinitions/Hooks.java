package stepdefinitions;

import com.aventstack.extentreports.ExtentReports;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.Base;
import utils.ExtentReporter;

public class Hooks extends Base{

    public static ExtentReports report;

    @Before
    public void launch(){
        report=ExtentReporter.generateExtentReport("reports");
        openBrowser();
    }

    @After
    public void teardown(){
        driver.quit();
        report.flush();
    }
}
