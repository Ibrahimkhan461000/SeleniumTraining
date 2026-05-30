package TestNgDemos.POMDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class reddifPage {

    WebDriver driver;

    @FindBy(xpath = "//input[@placeholder = 'Enter your full name']")
    WebElement fullName;
    @FindBy(css = "#login6c3f15ca")
    WebElement loginId;
    @FindBy(id = "newpasswd")
    WebElement password;
    @FindBy(id = "newpasswd1")
    WebElement confirmPassword;
    @FindBy(className = "day")
    WebElement drpDay;
    @FindBy(className = "middle")
    WebElement drpMonth;
    @FindBy(className = "year")
    WebElement drpYear;

    public reddifPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void setFullName(String fn){
        fullName.sendKeys(fn);
    }

    public void setLoginId(String rId){
        loginId.sendKeys(rId);
    }

    public void setPassword(String pwd){
        password.sendKeys(pwd);
        confirmPassword.sendKeys(pwd);
    }

    public void setBirthDate(String day, String month, String year){
        new Select(drpDay).selectByVisibleText(day);
        new Select(drpMonth).selectByVisibleText(month);
        new Select(drpYear).selectByVisibleText(year);
    }

    public String checkAvailablity() throws InterruptedException {
        driver.findElement(By.className("btn_checkavail")).click();
        Thread.sleep(5000);
        String msg = driver.findElement(By.id("check_availability")).getText();
        System.out.println(msg);

        return msg;
    }
}
