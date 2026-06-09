package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LogoutPage {
    WebDriver driver;
    public LogoutPage(WebDriver driver)
    {
        this.driver=driver;
    }
    //Locater
    By deletAcc=By.xpath("//a[@href='/logout']");

    //Actions
    public void LougoutClick()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(deletAcc)).click();
    }
}
