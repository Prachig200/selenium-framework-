package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frames {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();

        //approch1
        driver.switchTo().frame(0);

        //approch2  frame1
        WebElement frame1=driver.findElement(By.xpath("abc"));
        driver.switchTo().frame(frame1);

        driver.switchTo().defaultContent();
        WebElement frame2=driver.findElement(By.xpath("abc"));
        driver.switchTo().frame(frame2);

        //approch3
        //we can use frame name also

    }
}