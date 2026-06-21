package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selectdropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        Thread.sleep(5000);
        WebElement dropdown=driver.findElement(By.id("country"));
        Select abc = new Select(dropdown);
        //abc.selectByContainsVisibleText("France");
        //abc.selectByIndex(2);
        abc.selectByValue("germany");
    }
}