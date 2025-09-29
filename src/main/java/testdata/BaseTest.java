package testdata;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import initialization.DriverManager;
import utilities.LoggerUtil;
import utilities.ScreenshotUtil;

public class BaseTest {

    @BeforeMethod
    public void initialSetup() {
        LoggerUtil.info("Setting up test...");
        DriverManager.getDriver().manage().window().maximize();
        DriverManager.getDriver().manage().deleteAllCookies();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
    
        if (result.getStatus() == ITestResult.FAILURE) {
            String testName = result.getMethod().getMethodName();
            LoggerUtil.error("Test '" + testName + "' failed! Taking a screenshot.");
            ScreenshotUtil.takeScreenshot(testName);
        }

      
        DriverManager.quitDriver();
        LoggerUtil.info("Finishing test.");
        
        
    }
}
