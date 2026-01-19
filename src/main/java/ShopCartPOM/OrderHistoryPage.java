package ShopCartPOM;

import ShopCartPOM.AbstractClass.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v138.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrderHistoryPage extends AbstractPage {
    WebDriver driver;
    public OrderHistoryPage(WebDriver driver) {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(css = "tr td:nth-child(3)")
    List<WebElement> orders;

//    @FindBy(css=".totalRow button")
//    WebElement checkout;
    public Boolean VerifyOrderHistory(String productName) {
        Boolean list = orders.stream().anyMatch(s -> s.getText().equalsIgnoreCase(productName));
        return list;
    }
}
