package StepDefination;

import ShopCart.Base.BaseTest;
import ShopCartPOM.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.io.IOException;
import java.util.List;

public class StepDefinationimplement extends BaseTest {
    public LoginPage log;
    public ProductPage pro;
    public CartPage cart;
    public ConfirmPage con;
    @Given("I Landed on the Ecommerce page")
    public void I_Landed_on_the_Ecommerce_page() throws IOException {
        log =getLanding();
    }

    @Given ("^Logged in with username (.+) and password (.+)$")
    public void Logged_in_with_username_and_password(String Email,String password){

         pro=log.login(Email,password);
    }
    @When("^I add product (.+) to Cart$")
    public void i_add_product_to_Cart(String productName){
        List<WebElement> products=pro.Products();
        pro.getclick(productName);
    }
    @When("^Checkout (.+) and submit the order$")
    public void Checkout_and_submit_the_order(String productName,String country){
        cart=pro.GotoCartButton();
        Boolean list=cart.VerifyProduct(productName);
        Assert.assertTrue(list);
        PlaceOrder plac=cart.getcheckout();
        plac.getCountry(country);
        plac.getlistcountry();
        con=plac.getPlaceOrder();
    }
    @Then("{string} message is displayed on ConfirmationPage")
    public void message_displayed_on_ConfirmationPage(String string){
        String text=con.getConform();
        Assert.assertTrue(text.equalsIgnoreCase(string));
        driver.close();
    }

}
