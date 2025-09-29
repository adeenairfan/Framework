package utilities;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import initialization.DriverManager;
import initialization.ConfigManager;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

    /**
     * Captures a screenshot and saves it to the configured path.
     * The filename is generated with a timestamp to ensure uniqueness.
     * @param fileName The base name for the screenshot file.
     */
    public static void takeScreenshot(String fileName) {
        try {
            // Get the screenshot output as a File
            File screenshotFile = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);

            // Get the configured screenshot path from the properties file
            String screenshotPath = ConfigManager.getProperty("screenshot.path");
            File screenshotDirectory = new File(screenshotPath);
            if (!screenshotDirectory.exists()) {
                screenshotDirectory.mkdirs();
            }

            // Create a unique file name with a timestamp
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String destinationPath = screenshotPath + File.separator + fileName + "_" + timestamp + ".png";
            File destinationFile = new File(destinationPath);

            // Copy the file to the destination path
            FileUtils.copyFile(screenshotFile, destinationFile);
            LoggerUtil.info("Screenshot saved to: " + destinationFile.getAbsolutePath());

        } catch (IOException e) {
            LoggerUtil.error("Failed to take or save screenshot: " + e.getMessage());
        } catch (Exception e) {
            LoggerUtil.error("An unexpected error occurred while taking a screenshot: " + e.getMessage());
        }
    }
}
