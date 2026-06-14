package utils;

import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * TestListener class implements TestNG ITestListener interface.
 * Captures screenshots on test failure and logs the screenshot path.
 */
public class TestListener implements ITestListener {

    /**
     * Triggered when a test fails.
     * Captures screenshot and prints path to console.
     * @param result ITestResult containing test failure information
     */
    @Override
    public void onTestFailure(ITestResult result) {
        try {
            // Get the failed test name
            String testName = result.getName();
            
            // Get WebDriver from ThreadLocal storage (thread-safe)
            WebDriver driver = BaseTest.getDriver();
            
            if (driver != null) {
                // Capture screenshot
                String screenshotPath = ScreenshotUtil.takeScreenshot(driver, testName);
                
                // Print screenshot path to console
                String timestamp = LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                System.out.println("==========================================");
                System.out.println("[" + timestamp + "] TEST FAILED: " + testName);
                System.out.println("Screenshot Path: " + screenshotPath);
                System.out.println("==========================================");
            } else {
                System.err.println("ERROR: WebDriver is null. Unable to capture screenshot for: " + testName);
            }
        } catch (Exception e) {
            System.err.println("ERROR: Exception occurred while capturing screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Triggered when a test passes.
     * @param result ITestResult containing test pass information
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("[" + timestamp + "] TEST PASSED: " + result.getName());
    }
    
    /**
     * Triggered when a test is skipped.
     * @param result ITestResult containing test skip information
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("[" + timestamp + "] TEST SKIPPED: " + result.getName());
    }
}