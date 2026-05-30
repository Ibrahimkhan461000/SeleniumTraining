package SeleniumDemos;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class handlingAlerts {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        Alert alt;

        driver.findElement(By.id("name")).sendKeys("ibrahim");
        driver.findElement(By.id("alertbtn")).click();
        alt = driver.switchTo().alert();
        System.out.println(alt.getText());
        alt.accept();

        driver.close();
    }
}
