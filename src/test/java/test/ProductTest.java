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
public class ProductTest extends BaseTest {
    ProductPage productpage;
    @BeforeMethod
    public void setupdriver()
    {
        productpage=new ProductPage(BaseTest.getDriver());
    }

    @Test
    public void searchExistingproduct()
    {
        productpage.performSearch("Blue Top");
        List<WebElement> products=productpage.getProducts();
        Assert.assertEquals(products.size()>0,true);
        for(WebElement element : products)
        {
            System.out.println("Product Found: " + element.getText());
        }
    }

    @Test
    public void searchNonExistingproduct()
    {
        productpage.performSearch("hero Models");
        List<WebElement> products=productpage.getProducts();
        Assert.assertEquals(products.size()>0,false);
    }
    @Test
    public void PartialSearch()
    {
        productpage.performSearch("Blue");
        List<WebElement> products=productpage.getProducts();
        Assert.assertEquals(products.size()>0,true);
        for(WebElement element : products)
        {
            System.out.println("Product Found: " + element.getText());
        }
    }
}

