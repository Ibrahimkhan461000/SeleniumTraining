package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class handlingTables {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/?m=1");

        List<WebElement> headers = driver.findElements(By.xpath("//table/tbody/tr/th"));

        for (WebElement h : headers) {
            System.out.println(h.getText());
        }

        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
        System.out.println("Total Rows: " + rows.size());

        Random rnd = new Random();
        int i = rnd.nextInt(rows.size());

        System.out.println(rows.get(i).getText());

        driver.close();
    }
}
