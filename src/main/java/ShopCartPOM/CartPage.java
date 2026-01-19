package ShopCartPOM;

import ShopCartPOM.AbstractClass.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AbstractPage {
    WebDriver driver;

    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".cartSection h3")
    List<WebElement> object;

    @FindBy(css=".totalRow button")
    WebElement checkout;
    public Boolean VerifyProduct(String productName) {
        Boolean list = object.stream().anyMatch(s -> s.getText().equalsIgnoreCase(productName));
        return list;
    }
    public PlaceOrder getcheckout(){
        checkout.click();
        return new PlaceOrder(driver);
    }
}