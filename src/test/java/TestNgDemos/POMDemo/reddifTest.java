package TestNgDemos.POMDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class reddifTest {

    WebDriver driver;
    reddifPage redpage;

    @Test
    public void registration() throws InterruptedException {
        redpage.setFullName("Ibrahim Khan");
        redpage.setPassword("test123");
        redpage.setBirthDate("17", "MAR", "2000");
        String message = redpage.checkAvailablity();
    }

    @BeforeTest
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

        redpage = new reddifPage(driver);
    }

    @AfterTest
    public void tearDown(){
        driver.quit();
    }
}
