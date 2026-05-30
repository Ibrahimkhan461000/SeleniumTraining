package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class handlingDropDown {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

        WebElement drplist = driver.findElement(By.id("country"));
        Select countries = new Select(drplist);

        List<WebElement> allCountries = countries.getOptions();
        System.out.println("Total no of countries: " + allCountries.size());

        countries.selectByVisibleText("Finland");

        //countries.selectByIndex(72);

        System.out.println("Selected Country: " + countries.getFirstSelectedOption().getText());

        driver.close();
    }
}
