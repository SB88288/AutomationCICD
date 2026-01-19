package ShopCartPOM;

import ShopCartPOM.AbstractClass.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmPage extends AbstractPage {
    WebDriver driver;
    public ConfirmPage(WebDriver driver) {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(css=".hero-primary")
    WebElement massage;
    public String getConform(){
       String text= massage.getText();
       return text;
    }
}
