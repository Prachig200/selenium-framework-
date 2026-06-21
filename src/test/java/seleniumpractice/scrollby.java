package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scrollby {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        //scrollbypixel
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)","");

        //scrolltillelement
        WebElement ab=driver.findElement(By.name("abc"));
        js.executeScript("arguments[0].scrollIntoView();",ab);

        //scrolltillend
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");

        //scrolluppostion
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");

        //zoom
        js.executeScript("document.body.style.zoom='50%'");

        //zoomout
        js.executeScript("document.body.style.zoom='30%'");

    }
}