package test;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.LogoutPage;

import java.time.Duration;

public class LogoutTest extends BaseTest {
    private LoginPage loginPage;
    private LogoutPage logoutPage;

    @BeforeMethod
    public void setupPages() {
        loginPage = new LoginPage(BaseTest.getDriver());
        logoutPage = new LogoutPage(BaseTest.getDriver());
    }

    @Test
    public void logout() {
        loginPage.login("gopinegi0487@gmail.com", "Ayush@0487");
        logoutPage.LougoutClick();

        WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(10));
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/login']"))).isDisplayed(),
                "Signup / Login link should be visible after logout"
        );
    }
}
