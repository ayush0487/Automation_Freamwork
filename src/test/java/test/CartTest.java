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
import java.util.List;

public class CartTest extends BaseTest { 
    ProductPage productpage;
    CartPage cartpage;
    LoginPage loginpage;
    @BeforeMethod
    public void setupdriver()
    {
        productpage=new ProductPage(BaseTest.getDriver());
        cartpage=new CartPage(BaseTest.getDriver());
        loginpage=new LoginPage(BaseTest.getDriver());
    }
    @Test
    public void addTOcart()
    {
        productpage.performSearch("Blue Top");
        productpage.AddToCart();
        List<WebElement> cartItems=cartpage.getCartItems();
        String firstItemText = cartItems.get(0).getText();
        Assert.assertEquals(firstItemText,"Blue Top");
    }
    @Test
    public void addMultipleProducts()
    {
        productpage.performSearch("Blue Top");
        productpage.AddToCart();
        productpage.performSearch("men tshirt");
        productpage.AddToCart();
        List<WebElement> cartItems=cartpage.getCartItems();
        String firstItemText = cartItems.get(0).getText();
        Assert.assertEquals(firstItemText,"Blue Top");
        String secondItemText = cartItems.get(1).getText(); 
        Assert.assertEquals(secondItemText,"Men Tshirt");   
    }
    @Test
    public void checkOut()
    {
        loginpage.login("gopinegi0487@gmail.com","Ayush@0487");
        WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(10));
        WebElement deleteAccountLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/delete_account']"))
        );
        addMultipleProducts();
        cartpage.placeOrder("Ayush","4242424242424242","12","2023","123");
        Assert.assertTrue(BaseTest.getDriver().getCurrentUrl().contains("payment_done"),"Payment page should be loaded"
);
    }
}
