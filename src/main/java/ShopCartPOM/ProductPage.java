package ShopCartPOM;

import ShopCartPOM.AbstractClass.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class ProductPage extends AbstractPage {
    WebDriver driver;
    public ProductPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    //    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".card-body b")));
    @FindBy(css=".card-body")
    List<WebElement> products;
    By productBy=By.cssSelector(".card-body b");
    By show=By.id("toast-container");

    @FindBy(css=".ng-animating" )
    WebElement display;
    public List<WebElement> Products()
    {
        getElement(productBy);
        return products;
    }
    public WebElement getProduct(String productName){
        return Products().stream()
                .filter(product ->
                        product.findElement(By.cssSelector("b"))
                                .getText()
                                .equalsIgnoreCase(productName))
                .findFirst()
                .orElse(null);
    }
    public void getclick(String productName){
        WebElement product=getProduct(productName);
        if (product == null) {
            throw new RuntimeException("Product not found on page: " + productName);
        }
        product.findElement(By.cssSelector("button:last-of-type")).click();
        getElement(show);
        popDisplay(display);
    }
}