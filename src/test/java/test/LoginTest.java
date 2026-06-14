package test;
import base.BaseTest;
import pages.LoginPage;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class LoginTest extends BaseTest{
    LoginPage loginpage;
    @BeforeMethod
    public void setupdriver()
    {
        loginpage=new LoginPage(BaseTest.getDriver());
    }
    @Test
    public void ValidLOgin()
    {
        
        loginpage.login("gopinegi0487@gmail.com","Ayush@0487");
        WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(10));
        WebElement deleteAccountLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/delete_account']"))
        );
        Assert.assertTrue(deleteAccountLink.isDisplayed(), "Delete Account link should be visible after login");
    }
    @Test
    public void Invalidlogin()
    {
        loginpage.login("gopinegi0487@gmail.com","ayush0487");
        WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(10));
        WebElement errormsg=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Your email or password is incorrect!')]")));
        Assert.assertTrue(errormsg.isDisplayed(),"login is not working properly");
    }
    @Test
    public void  Invalidemail()
    {
        loginpage.login("gopinegi0487@gmail.com","ayush0487");
        WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(10));
        WebElement errormsg=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Your email or password is incorrect!')]")));
        Assert.assertTrue(errormsg.isDisplayed(),"login is not working properly");
    }
    @Test
    public void EmptyEmail()
    {

        loginpage.login(" ","ayush0487");
        WebElement emailField = BaseTest.getDriver().findElement(By.name("email"));
        String actualValidationMessage = emailField.getAttribute("validationMessage");
        String expectedValidationMessage = "Please fill out this field.";
        Assert.assertEquals(actualValidationMessage,expectedValidationMessage,"Empty fild ke bad bhi error nahi dikha ");
        
    }



}
