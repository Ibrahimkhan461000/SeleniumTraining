package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locateCssSelector1 {

    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");

        driver.findElement(By.cssSelector("input[name = 'email']")).sendKeys("test@gmail.com");
        driver.findElement(By.cssSelector("input[name = 'pass']")).sendKeys("test1122");
    }
}
