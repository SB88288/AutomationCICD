package ShopCart.TestCases;

import ShopCart.Base.BaseTest;
import ShopCartPOM.CartPage;
import ShopCartPOM.ProductPage;

import org.testng.Assert;
import org.testng.annotations.Test;



public class ErrorTest extends BaseTest {
    @Test(groups ="ErrorHandaling")
    public void getError(){
        String Email = "sb88288@gmail.com";
        String Password = "Sb@1245";
        log.login(Email,Password);
        Assert.assertEquals(log.getErrorMessage(),"Incorrect email or password.");
        driver.close();
    }
    @Test(groups="ProductErrorHandaling")
    public void getProductError() throws InterruptedException {
        String productName = "ZARA COAT 3";
        String Email = "sb882888@gmail.com";
        String Password = "Sb@12345";
        ProductPage pro=log.login(Email,Password);
//        List<WebElement> products=pro.Products();
        pro.Products();
        pro.getclick(productName);
        CartPage cart=pro.GotoCartButton();
        Boolean list=cart.VerifyProduct(productName);
        Assert.assertTrue(list);
        driver.close();
    }
}
