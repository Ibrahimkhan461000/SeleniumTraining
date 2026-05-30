package TestNgDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class GoogleAssignment {

    WebDriver driver;

    @Test(priority = 1, groups = "TopLinks")
    public void gmailTest() {
        driver.findElement(By.linkText("Gmail")).click();
    }

    @Test(priority = 2, groups = "TopLinks")
    public void imagesTest() {
        driver.findElement(By.linkText("Images")).click();
    }

    @Test(priority = 3, groups = "BottomLinks")
    public void advtTest() {
        driver.findElement(By.partialLinkText("Adv")).click();
    }

    @Test(priority = 4, groups = "BottomLinks")
    public void howSearchTest() {
        driver.findElement(By.partialLinkText("How")).click();
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        driver.get("https://google.com");
        System.out.println("Title: " + driver.getTitle());
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        System.out.println("Title: " + driver.getTitle());
    }

    @BeforeTest(alwaysRun = true)
    public void beforeTest() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterTest(alwaysRun = true)
    public void afterTest() {
        driver.close();
    }
}
