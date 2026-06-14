# Quick Start Guide - Screenshot Listener Framework

## 🚀 Getting Started in 5 Minutes

---

## Step 1: Verify File Changes ✅

Run your tests immediately. The following files have been created/modified:

```
✅ BaseTest.java           → MODIFIED (ThreadLocal WebDriver)
✅ ScreenshotUtil.java     → ENHANCED (production-ready)
✅ TestListener.java       → ENHANCED (improved error handling)
✅ testing.xml            → MODIFIED (listener registration)
```

---

## Step 2: Run Your Tests

### Option A: Maven (Recommended)
```bash
mvn clean test
```

### Option B: IDE
- Right-click `testing.xml` → Run
- Or: Right-click test class → Run as TestNG Suite

### Option C: Command Line
```bash
java -cp target/classes:target/test-classes org.testng.TestNG testing.xml
```

---

## Step 3: Check Screenshots

After test execution, check the `screenshots/` folder in your project root:

```
project_root/
└── screenshots/
    ├── LoginTest_20260614_143022.png         ✅ Failed test screenshot
    ├── RegisterTest_20260614_143045.png      ✅ Failed test screenshot
    └── CartTest_20260614_143108.png          ✅ Failed test screenshot
```

---

## Step 4: View Console Output

When tests fail, you'll see this in console:

```
==========================================
[2026-06-14 14:30:22] TEST FAILED: testValidLogin
Screenshot Path: screenshots/testValidLogin_20260614_143022.png
==========================================

==========================================
[2026-06-14 14:30:45] TEST FAILED: testInvalidRegistration
Screenshot Path: screenshots/testInvalidRegistration_20260614_143045.png
==========================================
```

---

## Step 5: Integrate Screenshots in Reports

You can parse `screenshots/` folder in your reporting tool:

```java
// Example: Generate HTML report with screenshots
@Override
public void onTestFailure(ITestResult result) {
    String screenshotPath = ScreenshotUtil.takeScreenshot(driver, result.getName());
    
    // Add to ExtentReports
    extent.addScreenCaptureFromPath(screenshotPath);
}
```

---

## ✨ What's New

### Before (❌ Issues)
```java
// OLD BaseTest.java
protected WebDriver driver;  // ❌ Instance variable - not accessible in listener

// OLD TestListener.java
BaseTest.driver  // ❌ ClassCastException - driver is not static
```

### After (✅ Fixed)
```java
// NEW BaseTest.java
private static final ThreadLocal<WebDriver> threadLocalDriver;
public static WebDriver getDriver() { ... }  // ✅ Thread-safe access

// NEW TestListener.java
WebDriver driver = BaseTest.getDriver();  // ✅ Works perfectly
```

---

## 📋 Checklist

Before running your tests, verify:

- [ ] `src/test/java/base/BaseTest.java` - Uses ThreadLocal (check for `threadLocalDriver`)
- [ ] `src/test/java/utils/ScreenshotUtil.java` - Saves to `screenshots/` folder
- [ ] `src/test/java/utils/TestListener.java` - Implements `ITestListener`
- [ ] `testing.xml` - Has `<listeners><listener class-name="utils.TestListener"/></listeners>`
- [ ] Test classes extend `BaseTest` (e.g., `class LoginTest extends BaseTest`)
- [ ] Test classes use `BaseTest.getDriver()` to get WebDriver

---

## 🔍 Verify Setup

### Check 1: Verify Listener Registration
```bash
grep -n "listener" testing.xml
```
Expected output:
```
3:<listener class-name="utils.TestListener"/>
```

### Check 2: Verify ThreadLocal in BaseTest
```bash
grep -n "ThreadLocal" src/test/java/base/BaseTest.java
```
Expected output:
```
10:    private static final ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();
```

### Check 3: Verify Screenshot Directory
```bash
# After running tests
ls -la screenshots/
```
Expected output:
```
-rw-r--r-- LoginTest_20260614_143022.png
-rw-r--r-- RegisterTest_20260614_143045.png
```

---

## 🎯 Common Usage Patterns

### Pattern 1: Basic Test Case
```java
@Test
public void testLoginFlow() {
    WebDriver driver = BaseTest.getDriver();
    
    // Your test code
    driver.findElement(By.id("email")).sendKeys("user@example.com");
    driver.findElement(By.id("password")).sendKeys("password");
    driver.findElement(By.id("login")).click();
    
    // If assertion fails → screenshot captured automatically
    Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
}
```

### Pattern 2: Multiple Test Methods
```java
@Test(priority = 1)
public void testLogin() { ... }  // If fails → screenshot captured

@Test(priority = 2)
public void testAddToCart() { ... }  // If fails → screenshot captured

@Test(priority = 3)
public void testCheckout() { ... }  // If fails → screenshot captured
```

### Pattern 3: Retry Failed Tests (Optional)
```java
@Test(retryAnalyzer = RetryAnalyzer.class)
public void testFlakeyOperation() {
    WebDriver driver = BaseTest.getDriver();
    // Test code
}
```

---

## 🛠️ Troubleshooting

### Issue: "WebDriver is null" Error

**Check 1:** Test class extends BaseTest
```java
public class LoginTest extends BaseTest {  // ✅ Correct
    @Test
    public void testLogin() { ... }
}
```

**Check 2:** Use `BaseTest.getDriver()` not local driver variable
```java
WebDriver driver = BaseTest.getDriver();  // ✅ Correct
// NOT: WebDriver driver = new ChromeDriver();
```

**Check 3:** Verify @BeforeMethod runs (BaseTest.setup())
- Check if test is marked with `@Ignore`
- Verify `@BeforeMethod` is not overridden
- Check TestNG configuration

---

### Issue: Screenshots Not Captured

**Check 1:** Verify listener is registered
```xml
<!-- testing.xml -->
<listeners>
    <listener class-name="utils.TestListener"/>  <!-- ✅ Must be here -->
</listeners>
```

**Check 2:** Verify test actually fails
- Assertions must fail for screenshot to trigger
- Listener only captures on `onTestFailure()`

**Check 3:** Check screenshots directory
```bash
ls -la screenshots/
```
If empty → No tests failed in last run

---

### Issue: Cannot Find Screenshots

**Check 1:** Run from project root
```bash
cd /path/to/automation-framework
mvn clean test
```

**Check 2:** Check current working directory
```java
System.out.println(System.getProperty("user.dir"));
```
Should print: `/path/to/automation-framework`

**Check 3:** Check file system
```bash
# macOS/Linux
find . -name "*.png" -type f

# Windows PowerShell
Get-ChildItem -Path . -Filter *.png -Recurse
```

---

## 📊 Sample Test Results

### Console Output Example
```
[TestNG] Running:
  /path/to/automation-framework/testing.xml

[2026-06-14 14:30:15] TEST PASSED: testLoginWithValidCredentials
[2026-06-14 14:30:22] TEST FAILED: testLoginWithInvalidCredentials
==========================================
[2026-06-14 14:30:22] TEST FAILED: testLoginWithInvalidCredentials
Screenshot Path: screenshots/testLoginWithInvalidCredentials_20260614_143022.png
==========================================
[2026-06-14 14:30:45] TEST PASSED: testRegisterValidUser
[2026-06-14 14:30:55] TEST SKIPPED: testCheckoutFlow
[2026-06-14 14:31:02] TEST FAILED: testCartUpdate
==========================================
[2026-06-14 14:31:02] TEST FAILED: testCartUpdate
Screenshot Path: screenshots/testCartUpdate_20260614_143102.png
==========================================

===============================================
Total tests run: 5, Failures: 2, Skips: 1, Passes: 2
===============================================
```

### File System After Tests
```
project/
├── screenshots/
│   ├── testLoginWithInvalidCredentials_20260614_143022.png
│   └── testCartUpdate_20260614_143102.png
├── target/
│   └── surefire-reports/
│       ├── emailable-report.html
│       └── testng-results.xml
└── testing.xml
```

---

## 🔄 Development Workflow

### Daily Development
```bash
# 1. Write test
nano src/test/java/test/NewTest.java

# 2. Run test
mvn clean test

# 3. Check failures
ls -la screenshots/

# 4. Fix test or application code

# 5. Re-run until all tests pass
mvn clean test
```

### Before Commit
```bash
# 1. Run complete test suite
mvn clean test

# 2. Check no unexpected failures
ls screenshots/ | wc -l  # Should be 0 if all pass

# 3. Commit code
git add .
git commit -m "Test updates"
```

---

## 🚀 Next Steps

1. **Run Tests:**
   ```bash
   mvn clean test
   ```

2. **Check Screenshots:**
   ```bash
   ls -la screenshots/
   ```

3. **Review Console Output:**
   - Look for `[TEST FAILED]` messages
   - Check screenshot paths printed

4. **Integrate with CI/CD:**
   - GitHub Actions: Archive `screenshots/` folder
   - Jenkins: Add post-build action to collect screenshots
   - Azure DevOps: Publish build artifact

5. **Extend Framework:**
   - Add more test classes
   - Extend Page Object Model
   - Add custom listeners if needed

---

## 📞 Support

If tests still don't capture screenshots:

1. **Check Test Output:**
   ```bash
   mvn clean test -X  # Verbose output
   ```

2. **Verify Files Modified:**
   ```bash
   cat src/test/java/base/BaseTest.java | grep ThreadLocal
   cat src/test/java/utils/TestListener.java | grep onTestFailure
   cat testing.xml | grep listener
   ```

3. **Check Permissions:**
   ```bash
   ls -la src/test/java/utils/
   ```

4. **Verify Dependencies:**
   ```bash
   mvn dependency:tree | grep selenium
   mvn dependency:tree | grep testng
   ```

---

**Framework Ready to Use!** ✅  
**Last Updated: 2026-06-14**  
**Questions? Check SCREENSHOT_LISTENER_DOCUMENTATION.md for detailed explanation**
