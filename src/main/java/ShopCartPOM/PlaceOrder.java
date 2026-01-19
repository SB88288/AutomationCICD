package ShopCartPOM;

import ShopCartPOM.AbstractClass.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class PlaceOrder extends AbstractPage {
    WebDriver driver;

    public PlaceOrder(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@placeholder='Select Country']")
    WebElement CountryName;

    public WebElement getCountry(String country) {
        CountryName.sendKeys(country);
        return CountryName;
    }

    @FindBy(xpath = "//span[@class='ng-star-inserted']")
    List<WebElement> dropdown;

    public void getlistcountry() {
        for (WebElement option : dropdown) {
            if (option.getText().equalsIgnoreCase("India")) {
                option.click();
                return;
            }
        }
    }
    @FindBy(css=".action__submit")
    WebElement button;
    public ConfirmPage getPlaceOrder(){
        button.click();
        return new ConfirmPage(driver);
    }
}
