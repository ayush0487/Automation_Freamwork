package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import java.util.List;
import org.openqa.selenium.JavascriptExecutor;
public class CartPage {
    WebDriver driver;
    public CartPage(WebDriver driver)
    {
        this.driver=driver;
    }
    // locator
    By Cart=By.xpath("//a[@href='/view_cart']");
    By cartDescription=By.xpath("//td[@class='cart_description']//a");
    // Action
    public List<WebElement> getCartItems()
    {
        driver.findElement(Cart).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartDescription));
        return driver.findElements(cartDescription);

    }



}
