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
    @BeforeMethod
    public void setupdriver()
    {
        productpage=new ProductPage(driver);
        cartpage=new CartPage(driver);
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
}
