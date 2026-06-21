package seleniumpractice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class explictwait
{
        public static void main(String[] args) {

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get("https://testautomationpractice.blogspot.com/");

            // Create Explicit Wait
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Wait until Name field is visible
            WebElement nameField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("name"))
            );

            nameField.sendKeys("Prachi");

            // Wait until Email field is visible
            WebElement emailField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("email"))
            );

            emailField.sendKeys("prachi@test.com");

            // Wait until Male radio button is clickable
            WebElement maleRadio = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("male"))
            );

            maleRadio.click();

            // Wait until Monday checkbox is clickable
            WebElement mondayCheckbox = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("monday"))
            );

            mondayCheckbox.click();

            System.out.println("Form filled successfully using Explicit Wait.");

            driver.quit();
        }
    }
    /*
    driver.findElement(By.id("alertBtn")).click();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.alertIsPresent());

    driver.switchTo().alert().accept();

     */