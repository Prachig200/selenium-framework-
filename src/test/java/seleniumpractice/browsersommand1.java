package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class browsersommand1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
        Thread.sleep(10);

        Set<String> windowid=driver.getWindowHandles();

        List<String> windowlist=new ArrayList(windowid);
        String parentwindowid=windowlist.get(0);
        String childwindowid=windowlist.get(1);

        driver.switchTo().window(childwindowid);
        driver.switchTo().window(parentwindowid);


        //driver.findElement(By.name("username")).sendKeys("Admin");
        //String s = driver.getWindowHandle();
        //System.out.println(s);


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        );

        username.sendKeys("admin");


}}
