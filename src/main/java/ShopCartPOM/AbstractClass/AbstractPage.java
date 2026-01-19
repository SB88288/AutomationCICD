package ShopCartPOM.AbstractClass;

//import ShopCartPOM.CartPage;
import ShopCartPOM.CartPage;
import ShopCartPOM.OrderHistoryPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractPage {
    WebDriver driver;
    public AbstractPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);

    }
//    public void getclickable(WebElement findby){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        wait.until(ExpectedConditions.elementToBeClickable(findby));
//    }

    public void getElement(By findby){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findby));
    }
    public void getErrorElement(WebElement findby){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(findby));
    }
    public void popDisplay(WebElement ele) {
        System.out.println("Toast message:"+ele.getText());
    }
//public void waitForToast(By findby) {
//    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//    wait.until(ExpectedConditions.invisibilityOfElementLocated(findby));
//}

    @FindBy(css ="[routerlink*='cart']")
    WebElement Cart;
    public CartPage GotoCartButton(){
        Cart.click();
        return new CartPage(driver);
    }
    @FindBy(css="[routerlink*='myorders']")
    WebElement orderbutton;
    public OrderHistoryPage getOrderButton(){
        orderbutton.click();
        return new OrderHistoryPage(driver);
    }
}