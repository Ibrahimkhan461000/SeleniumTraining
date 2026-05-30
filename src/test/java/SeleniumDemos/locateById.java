package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locateById {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://practicetestautomation.com/practice-test-login/");

        WebElement txtUserName = driver.findElement(By.id("username"));
        txtUserName.sendKeys("student");

        WebElement txtPassword = driver.findElement(By.id("password"));
        txtPassword.sendKeys("Password123");

        WebElement Loginbtn = driver.findElement(By.id("submit"));
        Loginbtn.click();

        driver.close();
    }
}
