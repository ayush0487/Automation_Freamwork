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
