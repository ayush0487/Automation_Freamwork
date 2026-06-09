package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import java.util.List;
import org.openqa.selenium.JavascriptExecutor;
public class ProductPage {
    WebDriver driver;
    public ProductPage(WebDriver driver)
    {
        this.driver=driver;
    }
    // locator
    By productbutt=By.xpath("//a[@href='/products']");
    By Search=By.id("search_product");
    By submit=By.id("submit_search");
    By productlist=By.xpath("//div[@class='productinfo text-center']/p");
    By searchedHeading = By.xpath("//h2[@class='title text-center' and text()='Searched Products']");
    By cartbutt=By.xpath("//a[@class='btn btn-default add-to-cart']");
    By countinueShoping=By.xpath("//button[@class='btn btn-success close-modal btn-block']");
    //Action
    public void clickProduct()
    {
        driver.findElement(productbutt).click();
    }

    public void entertext(String Text)
    {
        driver.findElement(Search).sendKeys(Text);
    }

    public void clickSubmit()
    {
        driver.findElement(submit).click();
    }

    public List<WebElement> getProducts()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(searchedHeading));
        return driver.findElements(productlist);
        
    }

    public void performSearch(String Text){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        clickProduct();
        wait.until(ExpectedConditions.visibilityOfElementLocated(Search));
        entertext(Text);
        clickSubmit();
    }

    public void AddToCart()
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        driver.findElement(cartbutt).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(countinueShoping));
        driver.findElement(countinueShoping).click();
        js.executeScript("window.scrollBy(0,-500)");    
    }

}
