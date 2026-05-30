package SeleniumDemos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getURL {

    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.selenium.dev/");

        String currentURL=driver.getCurrentUrl();
        System.out.println(currentURL);

        driver.quit();
    }
}
