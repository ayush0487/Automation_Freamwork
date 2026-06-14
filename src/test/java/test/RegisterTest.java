package test;
import base.BaseTest;
import pages.*;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class RegisterTest extends BaseTest{
    RegisterPage Registerpage;
    @BeforeMethod
    public void  setupdriver()
    {
        Registerpage=new RegisterPage(BaseTest.getDriver());
    }
    @Test
    public void ValidRegister()
    {
        Registerpage.Register("ayush","ts4624136@gmail.com","Ayush@0487","Ayush","Negi","#88 shiv dayal puri","Haryana","yamuna nagar","135001","1472583690");

        String expectedUrl = "https://automationexercise.com/account_created";
        WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(10));
        boolean accountCreated = wait.until(ExpectedConditions.urlToBe(expectedUrl));
        Assert.assertTrue(accountCreated, "Account was not created. Current URL: " + BaseTest.getDriver().getCurrentUrl());
    }

    @Test
    public void existingEmailTest()
    {
        Registerpage.emailTest("ayush", "ts4624136@gmail.com");
        WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(10));
        WebElement errorMessageElement = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@style='color: red;']"))
        );
        String actualErrorMessage = errorMessageElement.getText();
        String expectedErrorMessage = "Email Address already exist!";
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "Error message match nahi hua!");

    }
    @Test
    public void emptyEmailTest(){

        Registerpage.emailTest("ayush", " ");
        WebElement emailField = BaseTest.getDriver().findElement(By.xpath("//input[@data-qa='signup-email']"));
        String actualValidationMessage = emailField.getAttribute("validationMessage");
        String expectedValidationMessage = "Please fill out this field.";
        Assert.assertEquals(actualValidationMessage,expectedValidationMessage,"Empty fild ke bad bhi error nahi dikha ");
    }
}
