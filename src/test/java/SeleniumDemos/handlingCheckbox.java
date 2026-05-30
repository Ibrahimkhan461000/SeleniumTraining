package SeleniumDemos;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlingCheckbox {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        WebElement chkBox = driver.findElement(By.id("checkBoxOption2"));
        if(!chkBox.isSelected() && chkBox.isEnabled()) {
            chkBox.click();

            System.out.println("Selected: " + chkBox.isSelected());
            System.out.println("Enabled : " + chkBox.isEnabled());
            System.out.println("Visible : " + chkBox.isDisplayed());

            driver.close();
        }
    }
}
