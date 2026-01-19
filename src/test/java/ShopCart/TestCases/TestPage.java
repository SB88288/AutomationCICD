package ShopCart.TestCases;
import ShopCart.Base.BaseTest;
import ShopCartPOM.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class TestPage extends BaseTest {
//    void main(String[] args) throws InterruptedException {
//        String productName = "ZARA COAT 3";
//        String Email = "sb882888@gmail.com";
//        String Password = "Sb@12345";
//        String country="ind";
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//        LoginPage log=new LoginPage(driver);
//        log.Goto();
//        ProductPage pro=log.login(Email,Password);
//        List<WebElement>products=pro.Products();
//        pro.getclick(productName);
//        CartPage cart=pro.GotoCartButton();
//        Boolean list=cart.VerifyProduct(productName);
//        Assert.assertTrue(list);
//        PlaceOrder plac=cart.getcheckout();
//        plac.getCountry(country);
//        plac.getlistcountry();
//        ConfirmPage con=plac.getPlaceOrder();
//        String text=con.getConform();
//        Assert.assertTrue(text.equalsIgnoreCase("Thankyou for the order."));
//        driver.quit();
//
//    }
//    this using beacuse when json file is not created


//String productName = "ZARA COAT 3";
//    String Email = "sb882888@gmail.com";
//    String Password = "Sb@12345";

//    this using beacuse when json file is created
    String productName;
    String Email;
    String Password;
    String country="ind";
    @Test(dataProvider= "JsonData",groups = "testng1")
    public void Submitpage(HashMap<String,String>input) throws IOException, InterruptedException {
//        String productName = "ZARA COAT 3";
//        String Email = "sb882888@gmail.com";
//        String Password = "Sb@12345";
//        String country="ind";
        ProductPage pro=log.login(input.get("Email"),input.get("Password"));
        List<WebElement> products=pro.Products();
        pro.getclick(input.get("productName"));
        CartPage cart=pro.GotoCartButton();
        Boolean list=cart.VerifyProduct(input.get("productName"));
        Assert.assertTrue(list);
        PlaceOrder plac=cart.getcheckout();
        plac.getCountry(country);
        plac.getlistcountry();
        ConfirmPage con=plac.getPlaceOrder();
        String text=con.getConform();
        Assert.assertTrue(text.equalsIgnoreCase("Thankyou for the order."));
       driver.close();
    }
    @Test(dependsOnMethods ={"Submitpage"})
    public void OrderHistory(){
        ProductPage pro=log.login(Email,Password);
        OrderHistoryPage orderList=pro.getOrderButton();
        Assert.assertTrue(orderList.VerifyOrderHistory(productName));
        driver.close();
    }
    @DataProvider
//    What dataProvider does in testNg?
//=Basicaly help you to drive the data and pass the multiple data set.
    public Object[][] JsonData() throws IOException {
//        HashMap<String,String> hash=new HashMap<String,String>();
//        hash.put("Email","sb882888@gmail.com");
//        hash.put("Password","Sb@12345");
//        hash.put("productName","ZARA COAT 3");
//
//        HashMap<String,String> hash1=new HashMap<>();
//        hash1.put("Email","rahul2901@gmail.com");
//        hash1.put("Password","Sb@12345");
//        hash1.put("productName","ADIDAS ORIGINAL");
        List<HashMap<String,String>> Data=getdata();
        return new Object[][]{{Data.get(0)},{Data.get(1)}};
    }


}

