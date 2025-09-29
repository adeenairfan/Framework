package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;

/**
 * Singleton class to manage and generate Extent Reports.
 * This class ensures that a single instance of ExtentReports is used throughout the test execution.
 */
public class ExtentReportManager {

    private static ExtentReportManager instance;
    private ExtentReports extent;
    private ExtentTest test;

    /**
     * Private constructor to prevent external instantiation.
     * Initializes the ExtentReports with a Spark Reporter.
     */
    private ExtentReportManager() {
        // Path to save the report
        String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
        File reportDir = new File(System.getProperty("user.dir") + "/test-output");
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }

        // Initialize the reporter
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
        
        // Configure the reporter details
        sparkReporter.config().setDocumentTitle("Test Automation Report");
        sparkReporter.config().setReportName("Sauce Demo Web Automation Test Results");
        sparkReporter.config().setTheme(Theme.DARK);

        // Attach the reporter to ExtentReports
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        
        // Set system information to be displayed in the report
        extent.setSystemInfo("Host Name", "Localhost");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", "Test User");
    }

    /**
     * Provides the single instance of the ExtentReportManager class.
     * @return The single instance of ExtentReportManager.
     */
    public static synchronized ExtentReportManager getInstance() {
        if (instance == null) {
            instance = new ExtentReportManager();
        }
        return instance;
    }

    /**
     * Starts a new test in the report.
     * @param testName The name of the test to be created.
     * @return The created ExtentTest instance.
     */
    public ExtentTest startTest(String testName) {
        test = extent.createTest(testName);
        return test;
    }

    /**
     * Returns the current ExtentTest instance.
     * @return The current ExtentTest.
     */
    public ExtentTest getTest() {
        return test;
    }

    /**
     * Flushes the report to write all collected data to the HTML file.
     * This should be called at the end of the test suite execution.
     */
    public void flushReport() {
        if (extent != null) {
            extent.flush();
            LoggerUtil.info("Extent Report flushed successfully.");
        }
    }
}
