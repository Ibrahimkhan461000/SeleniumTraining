package SeleniumDemos;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class headlessBrowser {

    public static void main(String[] args) {

        ChromeOptions op = new ChromeOptions();
        op.addArguments("--headless");

        WebDriver driver = new ChromeDriver(op);
        driver.get("https://www.google.com/");

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        //if(title.equals("Google"))
        if(title.contains("Goo"))
            System.out.println("Title verified\nTest case pass");
        else
            System.out.println("Title not matching\nTest case fail");

        driver.close();


    }
}
