package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * ScreenshotUtil class provides utility methods for capturing screenshots.
 * Screenshots are saved with timestamp and test name for easy identification.
 */
public class ScreenshotUtil {

    // Directory where screenshots will be stored
    private static final String SCREENSHOT_DIR = "screenshots";
    
    // Timestamp format: yyyyMMdd_HHmmss
    private static final String TIMESTAMP_FORMAT = "yyyyMMdd_HHmmss";

    /**
     * Captures screenshot from WebDriver and saves it with timestamp.
     * 
     * Execution Flow:
     * 1. Generate timestamp (yyyyMMdd_HHmmss)
     * 2. Create file path: screenshots/[testName]_[timestamp].png
     * 3. Capture screenshot using TakesScreenshot
     * 4. Create screenshots directory if it doesn't exist
     * 5. Copy screenshot to destination folder
     * 6. Return the saved screenshot path
     * 
     * @param driver WebDriver instance for capturing screenshot
     * @param testName Name of the test (used in filename)
     * @return String representing the full path of saved screenshot
     * @throws RuntimeException if screenshot capture or save fails
     */
    public static String takeScreenshot(WebDriver driver, String testName) {
        try {
            // Validate inputs
            if (driver == null) {
                throw new IllegalArgumentException("WebDriver instance cannot be null");
            }
            if (testName == null || testName.trim().isEmpty()) {
                throw new IllegalArgumentException("Test name cannot be null or empty");
            }

            // Generate timestamp for unique filename
            String timeStamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern(TIMESTAMP_FORMAT));

            // Create file path: screenshots/testName_timestamp.png
            String filePath = SCREENSHOT_DIR + "/" + testName + "_" + timeStamp + ".png";

            // Capture screenshot from WebDriver
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Create destination file object
            File destFile = new File(filePath);

            // Create screenshots directory if it doesn't exist
            if (destFile.getParentFile() != null && !destFile.getParentFile().exists()) {
                boolean dirCreated = destFile.getParentFile().mkdirs();
                if (!dirCreated) {
                    System.err.println("WARNING: Failed to create screenshots directory");
                }
            }

            // Copy screenshot to destination folder
            Files.copy(
                    srcFile.toPath(),
                    destFile.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            return filePath;

        } catch (IOException e) {
            System.err.println("ERROR: Failed to save screenshot - IO Exception: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Screenshot capture failed: " + e.getMessage(), e);
        } catch (ClassCastException e) {
            System.err.println("ERROR: WebDriver does not support TakesScreenshot: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("WebDriver does not support screenshot capability", e);
        } catch (Exception e) {
            System.err.println("ERROR: Unexpected error during screenshot capture: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Unexpected error during screenshot capture: " + e.getMessage(), e);
        }
    }
}