package ShopCart.Base;

import ShopCartPOM.LoginPage;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BaseTest {
   public  WebDriver driver;
    public LoginPage log;
    public void getValue() throws IOException {
        Properties pros=new Properties();
        FileInputStream Stream=new FileInputStream("D:\\Selenium\\Project1\\src\\main\\java\\Project\\resources\\Global.Propertise");
        pros.load(Stream);
        String browserName=System.getProperty("browser")!=null ? System.getProperty("browser") :pros.getProperty("browser");
        if(browserName.equalsIgnoreCase("chrome")){
            driver=new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            driver=new FirefoxDriver();

        } else if (browserName.equalsIgnoreCase("Edge")) {
            driver=new EdgeDriver();

        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }
    @BeforeMethod
    public LoginPage getLanding() throws IOException {
        getValue();
        log=new LoginPage(driver);
        log.Goto();
        return log;
    }
    public List<HashMap<String, String>> getdata() throws IOException {
//        read JSon to String
        String value= FileUtils.readFileToString(new File("D:\\Selenium\\Project1\\src\\main\\java\\ShopCartPOM\\Data\\Data.Json"), StandardCharsets.UTF_8);

//        convert String to HashMap

        ObjectMapper mapper=new ObjectMapper();
        List<HashMap<String,String>> Data=mapper.readValue(value,new TypeReference<List<HashMap<String,String>>>(){});
        return Data;
    }
//It is take a screen short where testcase is failed
    public String getScreenShort(String testCaseName, WebDriver driver) throws IOException {
        TakesScreenshot ts=(TakesScreenshot) driver;
        File f=ts.getScreenshotAs(OutputType.FILE);
        File file=new File(System.getProperty("user.dir")+"//reports//"+ testCaseName+".png");
        FileUtils.copyFile(f,file);
        return System.getProperty("user.dir")+"//reports//"+ testCaseName+".png" ;
    }
    // log
}
