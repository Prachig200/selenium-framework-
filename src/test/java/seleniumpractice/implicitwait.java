package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class implicitwait {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Implicit Wait - applied globally
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        // Enter Name
        driver.findElement(By.id("name")).sendKeys("Prachi");

        // Enter Email
        driver.findElement(By.id("email")).sendKeys("prachi@test.com");

        // Select Male Radio Button
        driver.findElement(By.id("male")).click();

        // Select Monday Checkbox
        driver.findElement(By.id("monday")).click();
        Thread.sleep(2000);
        System.out.println("Form filled successfully.");

        driver.quit();
    }
}