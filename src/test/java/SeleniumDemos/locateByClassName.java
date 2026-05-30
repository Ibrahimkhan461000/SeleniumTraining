package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locateByClassName {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://google.com");

        WebElement searchBox = driver.findElement(By.className("gLFyf"));
        searchBox.sendKeys("Selenium");

        searchBox.sendKeys(Keys.ENTER);

        driver.close();
    }
}
