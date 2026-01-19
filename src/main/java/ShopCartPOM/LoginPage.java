package ShopCartPOM;

import ShopCartPOM.AbstractClass.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends AbstractPage {
    WebDriver driver;
    public LoginPage( WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(id="userEmail")
    WebElement UserEmail;
    @FindBy(id= "userPassword")
    WebElement UserPassword;
    @FindBy(id= "login")
    WebElement Button;
    @FindBy(css="[class*='flyInOut']")
    WebElement Errorpop_up;
    public ProductPage login(String Email, String Password){
        UserEmail.sendKeys(Email);
        UserPassword.sendKeys(Password);
        Button.click();
        return new ProductPage(driver);
    }
    public String getErrorMessage(){
        getErrorElement(Errorpop_up);
        return Errorpop_up.getText();
    }
    public void Goto(){
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");
    }
}


//ng-tns-c4-4 ng-star-inserted ng-trigger ng-trigger-flyInOut ngx-toastr toast-success