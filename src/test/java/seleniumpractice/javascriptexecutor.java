package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascriptexecutor {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        Thread.sleep(3000);
        WebElement abc=driver.findElement(By.name("name"));
        Thread.sleep(3000);
        JavascriptExecutor js=(JavascriptExecutor) driver;

        //alternate send keys
        js.executeScript("arguments[0].setAttribute('value','john')",abc);
        Thread.sleep(2000);

        //alternate click
        WebElement radio=driver.findElement(By.name("name"));
        js.executeScript("arguments[0].click()",radio);
        driver.close();
    }
}