package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.support.ui.Select;
public class RegisterPage {
    WebDriver driver;
    public RegisterPage(WebDriver driver)
    {
        this.driver=driver;
    }
    //locator
    By signuploginbutt=By.className("fa-lock");

    By Name=By.xpath("//input[@data-qa='signup-name']");

    By email=By.xpath("//input[@data-qa='signup-email']");

    By button=By.xpath("//button[@data-qa='signup-button']");

    By gender=By.id("id_gender1");

    By pass=By.id("password");

    By days=By.id("days");

    By month=By.id("months");

    By year=By.id("years");

    By FirstNmae=By.xpath("//input[@data-qa='first_name']");

    By LastName=By.xpath("//input[@data-qa='last_name']");

    By address=By.xpath("//input[@data-qa='address']");

    By country=By.id("country");

    By state=By.xpath("//input[@data-qa='state']");

    By city=By.xpath("//input[@data-qa='city']");

    By zipcode=By.xpath("//input[@data-qa='zipcode']");

    By mobilenumber=By.xpath("//input[@data-qa='mobile_number']");

    By submit=By.xpath("//button[@data-qa='create-account']");

    //action
    public void SignupLoginClick()
    {
        driver.findElement(signuploginbutt).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(Name));
    }

    public void enterName(String name)
    {
        
        driver.findElement(Name).sendKeys(name);
    }

    public void enetremail(String Email)
    {
        driver.findElement(email).sendKeys(Email);
    }

    public void buttonClick()
    {
        driver.findElement(button).click();
        
    }

    public void selgender()
    {
        driver.findElement(gender).click();
    }
    
    public void enterpass(String password)
    {
        driver.findElement(pass).sendKeys(password);
    }

    public void selectdate()
    {
        WebElement daydropdown=driver.findElement(days);
        WebElement monthdropdown=driver.findElement(month);
        WebElement yeardropdown=driver.findElement(year);
        Select selectdate=new Select(daydropdown);
        selectdate.selectByIndex(3);
        Select selectmoth=new Select(monthdropdown);
        selectmoth.selectByIndex(4);
        Select selectyear=new Select(yeardropdown);
        selectyear.selectByIndex(4);
    }

    public void enterfullName(String first,String last)
    {
        driver.findElement(FirstNmae).sendKeys(first);
        driver.findElement(LastName).sendKeys(last);
    }
    public void enetraddress(String addres,String stat,String cityy,String zip,String num)
    {
        driver.findElement(address).sendKeys(addres);
        WebElement countrydropdown=driver.findElement(country);
        Select selectcountry=new Select(countrydropdown);
        selectcountry.selectByIndex(0);
        driver.findElement(state).sendKeys(stat);
        driver.findElement(city).sendKeys(cityy);
        driver.findElement(zipcode).sendKeys(zip);
        driver.findElement(mobilenumber).sendKeys(num);
    }

    public void clickCreate()
    {
        driver.findElement(submit).click();
    }

    public void Register(String name, String email, String password, String first, String last, String addres, String stat, String cityy, String zip, String num)
    {
        SignupLoginClick();
        enterName(name);
        enetremail(email);
        buttonClick();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(gender));
        selgender();
        enterpass(password);
        selectdate();
        enterfullName(first, last);
        enetraddress(addres, stat, cityy, zip, num);
        clickCreate();
    }

    public void emailTest(String name, String email)
    {
        SignupLoginClick();
        enterName(name);
        enetremail(email);
        buttonClick();
    }

}
