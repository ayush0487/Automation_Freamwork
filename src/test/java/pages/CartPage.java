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
    By procedTOOrder=By.xpath("//a[@class='btn btn-default check_out']");
    By placeOrder=By.xpath("//a[@href='/payment']");
    By cardName=By.xpath("//input[@name='name_on_card']");
    By cardNumber=By.xpath("//input[@name='card_number']");
    By cardExpiryMonth=By.xpath("//input[@name='expiry_month']");
    By cardExpiryYear=By.xpath("//input[@name='expiry_year']");
    By cardCVV=By.xpath("//input[@name='cvc']");
    By paybutton=By.id("submit");
    By heading=By.className("heading");

    // Action
    public List<WebElement> getCartItems()
    {
        driver.findElement(Cart).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartDescription));
        return driver.findElements(cartDescription);

    }
    public void proceedToOrder()
    {
        // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
        // JavascriptExecutor js = (JavascriptExecutor) driver;
        // js.executeScript("window.scrollBy(0,800)");
        driver.findElement(procedTOOrder).click();
    }
    public void FillCardDetails(String cardName1,String cardNumber1,String cardExpiryMonth1,String cardExpiryYear1,String cardCVV1)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,800)");
        driver.findElement(placeOrder).click();
        driver.findElement(cardName).sendKeys(cardName1);
        driver.findElement(cardNumber).sendKeys(cardNumber1);
        driver.findElement(cardExpiryMonth).sendKeys(cardExpiryMonth1);
        driver.findElement(cardExpiryYear).sendKeys(cardExpiryYear1);
        driver.findElement(cardCVV).sendKeys(cardCVV1);
    }
    public void placeOrder()
    {
        driver.findElement(paybutton).click();
    }   
    public void placeOrder(String cardName1,String cardNumber1,String cardExpiryMonth1,String cardExpiryYear1,String cardCVV1)
    {
        proceedToOrder();
        FillCardDetails(cardName1,cardNumber1,cardExpiryMonth1,cardExpiryYear1,cardCVV1);
        placeOrder();
    }



}
