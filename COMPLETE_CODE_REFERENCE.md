# Quick Reference - Complete Code Implementation

## Complete Source Files

---

## 1️⃣ BaseTest.java
**Location:** `src/test/java/base/BaseTest.java`

```java
package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.DriverFactory;

/**
 * BaseTest class provides common setup and teardown for all test classes.
 * WebDriver is stored in ThreadLocal for thread-safe access across listeners.
 */
public class BaseTest {
    
    // ThreadLocal to maintain driver instance per thread (thread-safe)
    private static final ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();
    
    /**
     * Get current thread's WebDriver instance
     * @return WebDriver instance for current thread
     */
    public static WebDriver getDriver() {
        return threadLocalDriver.get();
    }
    
    /**
     * Set WebDriver instance for current thread
     * @param driver WebDriver instance to store
     */
    public static void setDriver(WebDriver driver) {
        threadLocalDriver.set(driver);
    }
    
    /**
     * Remove WebDriver from ThreadLocal
     */
    public static void removeDriver() {
        threadLocalDriver.remove();
    }
    
    @BeforeMethod
    public void setup() {
        WebDriver driver = DriverFactory.getDriver();
        setDriver(driver);
        driver.get("https://automationexercise.com");
    }
    
    @AfterMethod
    public void teardown() {
        WebDriver driver = getDriver();
        if (driver != null) {
            driver.quit();
            removeDriver();
        }
    }
}
```

---

## 2️⃣ ScreenshotUtil.java
**Location:** `src/test/java/utils/ScreenshotUtil.java`

```java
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
```

---

## 3️⃣ TestListener.java
**Location:** `src/test/java/utils/TestListener.java`

```java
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
```

---

## 4️⃣ testing.xml (Complete)
**Location:** `testing.xml` (in project root)

```xml
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">

<suite name="Automation Suite">

    <!-- Global Listener Registration -->
    <!-- This listener will be applied to all tests in the suite -->
    <listeners>
        <listener class-name="utils.TestListener"/>
    </listeners>

    <!-- Test Definition -->
    <test name="Login Test">
        <classes>
            <class name="test.LoginTest"/>
            <class name="test.LogoutTest"/>
        </classes>
    </test>

    <!-- Additional Test Suites can be added below -->
    <!-- <test name="Product Test">
        <classes>
            <class name="test.ProductTest"/>
            <class name="test.CartTest"/>
        </classes>
    </test> -->

</suite>
```

---

## 5️⃣ Example Test Class Using the Framework
**Location:** `src/test/java/test/LoginTest.java`

```java
package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;

/**
 * LoginTest class - demonstrates usage of the framework
 * Inherits from BaseTest to get setup/teardown and listener functionality
 */
public class LoginTest extends BaseTest {

    /**
     * Test Case 1: Valid Login
     * If this test fails, screenshot is automatically captured by TestListener
     */
    @Test
    public void testValidLogin() {
        WebDriver driver = BaseTest.getDriver();
        
        // Enter email
        driver.findElement(By.xpath("//input[@data-qa='login-email']"))
              .sendKeys("user@example.com");
        
        // Enter password
        driver.findElement(By.xpath("//input[@data-qa='login-password']"))
              .sendKeys("password123");
        
        // Click login button
        driver.findElement(By.xpath("//button[@data-qa='login-button']"))
              .click();
        
        // Wait and assert - if assertion fails, screenshot is captured automatically
        driver.manage().timeouts().implicitlyWait(
            java.time.Duration.ofSeconds(5)
        );
        
        Assert.assertTrue(
            driver.getCurrentUrl().contains("dashboard"),
            "Login failed - Dashboard URL not found"
        );
    }

    /**
     * Test Case 2: Invalid Login
     * Demonstrates another test that may fail
     */
    @Test
    public void testInvalidLogin() {
        WebDriver driver = BaseTest.getDriver();
        
        driver.findElement(By.xpath("//input[@data-qa='login-email']"))
              .sendKeys("invalid@example.com");
        
        driver.findElement(By.xpath("//input[@data-qa='login-password']"))
              .sendKeys("wrongpassword");
        
        driver.findElement(By.xpath("//button[@data-qa='login-button']"))
              .click();
        
        // Assertion - failure triggers screenshot capture
        Assert.assertTrue(
            driver.findElement(By.xpath("//div[@data-qa='error-message']")).isDisplayed(),
            "Error message not displayed"
        );
    }
}
```

---

## Execution Flow Summary

```
TEST EXECUTION FLOW:
═══════════════════════════════════════════════════════════════════

┌─ Setup Phase (@BeforeMethod)
│  ├─ DriverFactory.getDriver() → Creates ChromeDriver
│  ├─ BaseTest.setDriver(driver) → Stores in ThreadLocal
│  └─ driver.get(URL) → Navigates to application
│
├─ Test Execution (@Test)
│  ├─ Test Step 1: Interact with UI
│  ├─ Test Step 2: Verify assertions
│  └─ ...
│
├─ Test Result
│  ├─ PASS → onTestSuccess() → Console: "[timestamp] TEST PASSED"
│  │
│  └─ FAIL → onTestFailure() (LISTENER TRIGGERED)
│     ├─ Get test name from ITestResult
│     ├─ Get WebDriver using BaseTest.getDriver()
│     ├─ Call ScreenshotUtil.takeScreenshot()
│     │  ├─ Generate timestamp: yyyyMMdd_HHmmss format
│     │  ├─ Create path: screenshots/testName_timestamp.png
│     │  ├─ Capture screenshot via TakesScreenshot
│     │  ├─ Create screenshots/ directory (if not exists)
│     │  ├─ Save screenshot file
│     │  └─ Return file path
│     └─ Print to console:
│        ==========================================
│        [2026-06-14 14:30:22] TEST FAILED: testName
│        Screenshot Path: screenshots/testName_20260614_143022.png
│        ==========================================
│
└─ Teardown Phase (@AfterMethod)
   ├─ Get driver from BaseTest.getDriver()
   ├─ driver.quit() → Close browser
   └─ BaseTest.removeDriver() → Clean up ThreadLocal
```

---

## Key Points ✅

| Aspect | Implementation | Benefit |
|--------|---|---|
| **Driver Storage** | ThreadLocal | Thread-safe, auto-cleanup |
| **Listener Type** | ITestListener | Captures on failure automatically |
| **Listener Registration** | testing.xml | Centralized, maintainable |
| **Screenshot Location** | screenshots/ (project root) | Easy to access and archive |
| **Filename Format** | testName_yyyyMMdd_HHmmss.png | Unique, sortable, identifiable |
| **Exception Handling** | Try-catch with logging | Robust, debuggable |
| **Best Practices** | All implemented | Production-ready code |

---

## Common Questions

**Q: Where are screenshots saved?**  
A: `project_root/screenshots/` directory. Auto-created if missing.

**Q: What happens if a test passes?**  
A: No screenshot is captured. Listener only captures on failure.

**Q: Can I use @Listeners annotation?**  
A: No. Framework uses XML registration only (as per requirements).

**Q: Do I need to modify test classes?**  
A: Just extend `BaseTest` and call `BaseTest.getDriver()` to get WebDriver. Screenshot capture is automatic.

**Q: What if TestListener fails?**  
A: Exception is caught and logged. Test failure is not masked.

**Q: Can I add multiple listeners?**  
A: Yes. Add multiple `<listener>` tags in testing.xml `<listeners>` section.

**Q: Is ThreadLocal necessary?**  
A: Yes. Essential for parallel test execution without driver conflicts.

---

**Framework Status: ✅ Production Ready**  
**Last Updated: 2026-06-14**
