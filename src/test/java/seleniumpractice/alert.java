package seleniumpractice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class alert {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button")).click();
        Thread.sleep(5000);

        Alert myalert=driver.switchTo().alert();
        System.out.println(myalert.getText());
        myalert.accept();
        myalert.dismiss();

        //inputbox
        myalert.sendKeys("abc");
        myalert.accept();

        //waitconditionoptional
        WebDriverWait mywait =new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert myalert1=mywait.until(ExpectedConditions.alertIsPresent());
        myalert1.accept();
    }
}