package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locateByCssSelector {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://login.salesforce.com/?locale=in");

        driver.findElement(By.cssSelector("#username")).sendKeys("ibrahim");
        driver.findElement(By.cssSelector(".password")).sendKeys("ibkkk");
        driver.findElement(By.cssSelector(".password")).clear();
    }
}
