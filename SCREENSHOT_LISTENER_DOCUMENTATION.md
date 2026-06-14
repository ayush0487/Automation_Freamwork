# Selenium Java TestNG Screenshot & Listener Implementation Guide

## Overview
This document explains the complete implementation of screenshot capture on test failure using TestNG listeners in a Selenium Java automation framework.

---

## 📋 Files Modified/Created

### 1. **BaseTest.java** (Modified)
**Location:** `src/test/java/base/BaseTest.java`

**Key Changes:**
- Replaced instance-level `WebDriver` with **ThreadLocal** storage
- Added static methods: `getDriver()`, `setDriver()`, `removeDriver()`
- Implemented proper driver lifecycle management
- Thread-safe driver sharing with listeners

**Why ThreadLocal?**
- ✅ Thread-safe for parallel test execution
- ✅ Automatic cleanup per thread
- ✅ Best practice for multi-threaded environments
- ✅ Eliminates driver conflicts in concurrent tests

```java
private static final ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();

public static WebDriver getDriver() {
    return threadLocalDriver.get();
}

public static void setDriver(WebDriver driver) {
    threadLocalDriver.set(driver);
}

public static void removeDriver() {
    threadLocalDriver.remove();
}
```

---

### 2. **ScreenshotUtil.java** (Enhanced)
**Location:** `src/test/java/utils/ScreenshotUtil.java`

**Features:**
- Takes screenshot using Selenium's `TakesScreenshot`
- Saves in `screenshots/` directory (project root)
- Filename format: `[testName]_[yyyyMMdd_HHmmss].png`
- Returns screenshot file path
- Comprehensive exception handling
- Input validation (null checks)
- Detailed JavaDoc with execution flow

**Screenshot Filename Example:**
```
screenshots/
├── LoginTest_20260614_143022.png
├── RegisterTest_20260614_143045.png
└── CartTest_20260614_143108.png
```

---

### 3. **TestListener.java** (Enhanced)
**Location:** `src/test/java/utils/TestListener.java`

**Implementation:**
- Implements `ITestListener` interface
- Captures screenshot **only on test failure** (`onTestFailure()`)
- Retrieves WebDriver using `BaseTest.getDriver()` (ThreadLocal)
- Logs screenshot path with timestamp
- Additional callbacks for test pass and skip
- Full error handling and logging

**Listener Callbacks Implemented:**
- `onTestFailure()` - Captures screenshot on failure
- `onTestSuccess()` - Logs successful test completion
- `onTestSkipped()` - Logs skipped tests

---

### 4. **testing.xml** (Modified)
**Location:** `testing.xml`

**Key Addition:**
```xml
<!-- Global Listener Registration -->
<listeners>
    <listener class-name="utils.TestListener"/>
</listeners>
```

**Why XML-based Registration?**
- ✅ Centralized listener management
- ✅ No code changes needed to enable/disable listener
- ✅ Easy to add multiple listeners
- ✅ More maintainable than `@Listeners` annotation
- ✅ Applies to all tests in suite automatically

---

## 🔄 Execution Flow Diagram

```
┌─────────────────────┐
│   Test Execution    │
└──────────┬──────────┘
           │
           ├─ @BeforeMethod (BaseTest)
           │  ├─ driver = DriverFactory.getDriver()
           │  ├─ BaseTest.setDriver(driver)  [ThreadLocal]
           │  └─ driver.get(URL)
           │
           ├─ @Test Method
           │  │
           │  ├─ Test PASSES ✓
           │  │  └─ onTestSuccess() → Logs success message
           │  │
           │  └─ Test FAILS ✗
           │     └─ TestListener.onTestFailure() TRIGGERED
           │        ├─ Get failed test name
           │        ├─ Call BaseTest.getDriver()
           │        ├─ Call ScreenshotUtil.takeScreenshot()
           │        │  ├─ Generate timestamp (yyyyMMdd_HHmmss)
           │        │  ├─ Create path: screenshots/testName_timestamp.png
           │        │  ├─ Capture screenshot via TakesScreenshot
           │        │  ├─ Create screenshots directory
           │        │  ├─ Save screenshot file
           │        │  └─ Return file path
           │        └─ Print screenshot path to console
           │
           └─ @AfterMethod (BaseTest)
              ├─ Get driver from ThreadLocal
              ├─ driver.quit()
              └─ BaseTest.removeDriver()  [Cleanup]
```

---

## 📝 Code Examples

### Example 1: Using in a Test Class

```java
package test;

import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        WebDriver driver = BaseTest.getDriver();
        
        // Your test automation code
        driver.findElement(By.id("email")).sendKeys("user@example.com");
        driver.findElement(By.id("password")).sendKeys("password");
        driver.findElement(By.id("loginBtn")).click();
        
        // Assertion - if fails, listener captures screenshot automatically
        Assert.assertTrue(driver.getTitle().contains("Dashboard"));
    }
    
    @Test
    public void testInvalidLogin() {
        WebDriver driver = BaseTest.getDriver();
        
        driver.findElement(By.id("email")).sendKeys("invalid@example.com");
        driver.findElement(By.id("password")).sendKeys("wrong");
        driver.findElement(By.id("loginBtn")).click();
        
        // If this assertion fails, screenshot is captured automatically
        Assert.assertTrue(driver.findElement(By.id("errorMsg")).isDisplayed());
    }
}
```

### Example 2: Console Output on Failure

```
==========================================
[2026-06-14 14:30:22] TEST FAILED: testValidLogin
Screenshot Path: screenshots/testValidLogin_20260614_143022.png
==========================================
```

### Example 3: Running Tests from Command Line

```bash
# Run tests using Maven
mvn clean test

# Run specific testng.xml
mvn test -Dsuite=testing.xml

# Run with different browser (if configured)
mvn test -Dbrowser=firefox
```

---

## ✅ Best Practices Implemented

### 1. **Thread Safety**
- ✅ ThreadLocal for WebDriver storage
- ✅ Safe for parallel test execution
- ✅ No global state conflicts

### 2. **Exception Handling**
- ✅ Try-catch blocks in all critical sections
- ✅ Proper error messages in console
- ✅ Graceful degradation (continues even if screenshot fails)

### 3. **Proper Packaging**
- ✅ Consistent package names (base, pages, test, utils)
- ✅ Proper import statements
- ✅ No unused imports

### 4. **Timestamp Format**
- ✅ Format: `yyyyMMdd_HHmmss`
- ✅ Easily sortable in file system
- ✅ Prevents duplicate filenames

### 5. **File Management**
- ✅ Auto-creates `screenshots/` directory
- ✅ Overwrites existing screenshots with same name
- ✅ Returns file path for logging/reporting

### 6. **Logging & Documentation**
- ✅ Comprehensive JavaDoc comments
- ✅ Console logging with timestamps
- ✅ Error messages with stack traces

### 7. **Separation of Concerns**
- ✅ `DriverFactory` - Driver creation
- ✅ `BaseTest` - Setup/Teardown & driver storage
- ✅ `ScreenshotUtil` - Screenshot capture
- ✅ `TestListener` - Event handling
- ✅ `testing.xml` - Configuration

---

## 🚀 Running the Framework

### Prerequisites
```xml
<!-- pom.xml should contain these dependencies -->
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.x.x</version>
</dependency>

<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>7.x.x</version>
</dependency>

<dependency>
    <groupId>io.github.bonigarcia</groupId>
    <artifactId>webdrivermanager</artifactId>
    <version>5.x.x</version>
</dependency>
```

### Run Tests

**Option 1: Maven Command Line**
```bash
mvn clean test
```

**Option 2: Maven with Specific Suite**
```bash
mvn clean test -Dtest=testing.xml
```

**Option 3: Run from IDE (IntelliJ IDEA)**
- Right-click on `testing.xml` → Run
- Or: Right-click on test class → Run As → TestNG Suite

**Option 4: Command Line with TestNG**
```bash
java -cp target/classes:target/test-classes org.testng.TestNG testing.xml
```

---

## 📁 Final Project Structure

```
automation-framework/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/ayush/
│   │   │       └── Main.java
│   │   └── resources/
│   │
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   └── BaseTest.java              [MODIFIED]
│       │   ├── pages/
│       │   │   ├── LoginPage.java
│       │   │   ├── CartPage.java
│       │   │   └── ...
│       │   ├── test/
│       │   │   ├── LoginTest.java
│       │   │   ├── CartTest.java
│       │   │   └── ...
│       │   └── utils/
│       │       ├── DriverFactory.java
│       │       ├── ScreenshotUtil.java       [ENHANCED]
│       │       └── TestListener.java         [ENHANCED]
│       └── resources/
│
├── screenshots/                              [AUTO-CREATED]
│   ├── LoginTest_20260614_143022.png
│   ├── RegisterTest_20260614_143045.png
│   └── ...
│
├── testing.xml                               [MODIFIED]
├── pom.xml
└── SCREENSHOT_LISTENER_DOCUMENTATION.md      [THIS FILE]
```

---

## 🔍 Troubleshooting

### Issue: Screenshots not being captured
**Solution:**
- Verify `listeners` section exists in `testing.xml`
- Check WebDriver is properly initialized in `BaseTest.setup()`
- Ensure test class extends `BaseTest`
- Check console for error messages

### Issue: `WebDriver is null` error
**Solution:**
- Make sure `@BeforeMethod` runs before test (BaseTest.setup())
- Verify test class extends `BaseTest`
- Check TestNG configuration is correct

### Issue: Screenshot file path is incorrect
**Solution:**
- Verify `screenshots/` directory exists in project root
- Check file permissions (read/write)
- Ensure timestamp format is correct (yyyyMMdd_HHmmss)

### Issue: Screenshots directory not created
**Solution:**
- Run tests from project root directory
- Check file system permissions
- Verify `SCREENSHOT_DIR` constant in `ScreenshotUtil.java`

---

## 📊 Integration with CI/CD Pipelines

### GitHub Actions Example
```yaml
- name: Run Tests with Screenshot Capture
  run: mvn clean test
  
- name: Archive Screenshots on Failure
  if: failure()
  uses: actions/upload-artifact@v2
  with:
    name: screenshots
    path: screenshots/
```

### Jenkins Pipeline Example
```groovy
stage('Run Tests') {
    steps {
        sh 'mvn clean test'
    }
    post {
        failure {
            archiveArtifacts artifacts: 'screenshots/**', 
                            allowEmptyArchive: true
        }
    }
}
```

---

## 📚 Key Takeaways

1. **ThreadLocal WebDriver** ensures thread-safe driver sharing with listeners
2. **TestNG Listener** captures screenshots automatically on test failure
3. **XML-based Registration** keeps configuration centralized and maintainable
4. **Timestamp Naming** prevents screenshot name collisions
5. **Exception Handling** ensures framework robustness
6. **Auto Directory Creation** simplifies setup and deployment

---

## 📞 Support & Questions

For any issues or clarifications:
1. Check the troubleshooting section above
2. Verify all files are in correct packages
3. Ensure dependencies are installed via Maven
4. Check TestNG version compatibility (7.x.x recommended)

---

**Last Updated:** 2026-06-14  
**Framework Version:** 1.0  
**Status:** Production Ready ✅
