package TestNgDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class KeywordDrivenFramework {

    File f1;
    FileInputStream fis;
    Properties prop;
    WebDriver driver;

    @Test
    public void loginTest(){
        driver.findElement(By.id(prop.getProperty("userID"))).sendKeys(prop.getProperty("username"));
        driver.findElement(By.id(prop.getProperty("userPass"))).sendKeys(prop.getProperty("password"));
        driver.findElement(By.id(prop.getProperty("SignIn"))).click();
    }

    @BeforeTest
    public void setUp() throws IOException {
        f1 = new File("src/test/java/TestNgDemos/MyLocators.properties");
        fis = new FileInputStream(f1);
        prop = new Properties();
        prop.load(fis);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(prop.getProperty("url"));
    }

    @AfterTest
    public void tearDown(){
        driver.close();
    }
}
