package TestNgDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class AssertionDemo {

    WebDriver driver;
    String expUrl = "https://www.saucedemo.com/inventory.html", actUrl;

    @Test(dataProvider = "getLoginData")
    public void login(String un, String ps) {
        driver.findElement(By.id("user-name")).sendKeys(un);
        driver.findElement(By.id("password")).sendKeys(ps);
        driver.findElement(By.id("login-button")).click();

        actUrl = driver.getCurrentUrl();

        //Assert.assertEquals(actUrl, expUrl);
        //Assert.assertTrue(actUrl.equals(expUrl));
        Assert.assertTrue(actUrl.contains("inventory"));
    }

    @DataProvider
    public Object[][] getLoginData() {
        return new Object[][] {
                new Object[] { "standard_user", "secret_sauce" },
                new Object[] { "ibrahim", "ibrahim123" },
                new Object[] { "performance_glitch_user", "secret_sauce" },
        };

    }

    @BeforeMethod
    public void clearTextBoxes() {
        //driver.findElement(By.id("user-name")).clear();
        //driver.findElement(By.id("password")).clear();
        driver.navigate().refresh();
    }

    @AfterMethod
    public void logout() {
        if (driver.getCurrentUrl().contains("inventory")) {
            driver.findElement(By.id("react-burger-menu-btn")).click();
            driver.findElement(By.linkText("Logout")).click();

            System.out.println("Login Successful!!!\nTest case pass");
        }
        else {
            System.out.println("Invalid credetionals!!!\nTest case fail");
        }
    }

    @BeforeTest
    public void beforeTest() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");
    }

    @AfterTest
    public void afterTest() {
        driver.close();
    }
}
