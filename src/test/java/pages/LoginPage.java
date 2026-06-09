package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

// Page object for login-related actions on the authentication screen.
public class LoginPage {
    WebDriver  driver;
    
    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
    }
    //locator
    By signuploginbutt=By.className("fa-lock");

    By email=By.xpath("//input[@data-qa='login-email']");

    By pass=By.xpath("//input[@data-qa='login-password']");

    By submit=By.xpath("//button[@data-qa='login-button']");
    //Action

    public void clickonsignuplogin()
    {
        driver.findElement(signuploginbutt).click();
    }

    public void enteremail(String email1)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(email));
        driver.findElement(email).sendKeys(email1);;
    }
    public void enterpass(String password1)
    {
        driver.findElement(pass).sendKeys(password1);;
    }
    public void clicksubmit()
    {
        driver.findElement(submit).click();
    }

    

    public void login(String email1,String password1)
    {
        clickonsignuplogin();

        enteremail(email1);

        enterpass(password1);

        clicksubmit();
    }

}
