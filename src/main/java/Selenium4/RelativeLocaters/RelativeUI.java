package Selenium4.RelativeLocaters;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class RelativeUI {

    WebDriver driver;
    @BeforeClass
    public void getElement(){
        this.driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://rahulshettyacademy.com/angularpractice/");
    }
    @Test
    public void getlink() throws IOException {
        WebElement name=driver.findElement(By.cssSelector("[name='name']"));
        System.out.println(driver.findElement(with(By.tagName("label")).above(name)).getText());

        WebElement checkbox= driver.findElement(By.className("form-check-label"));
        driver.findElement(with(By.tagName("input")).toLeftOf(checkbox)).click();

//        how to invoking multiple tabs

//        Note: using driver.switchTo().newWindow(Declear the type window);

        driver.switchTo().newWindow(WindowType.TAB);
        Set<String>window=driver.getWindowHandles();
        Iterator<String> it=window.iterator();
        String parentId=it.next();             //next using to move to next element or link and hasnext they check that if next have a element or link then move on
        String childId= it.next();
        driver.switchTo().window(childId);

//        Here we perform to grab any Text child Tab and pasted it parent class name flied;
        driver.get("https://rahulshettyacademy.com/");
        String course= driver.findElements(By.cssSelector("a[href*='https://courses.rahulshettyacademy.com/p']")).get(0).getText();
        driver.switchTo().window(parentId);
        driver.findElement(By.cssSelector("[name='name']")).sendKeys(course);

//        Screenshort
       File file= checkbox.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file,new File("C:\\Users\\check.jpg"));

//        Get Width and Height

//        note:using getRect()

        System.out.println(checkbox.getRect().getDimension().getHeight());
        System.out.println(checkbox.getRect().getDimension().getWidth());


    }
}
