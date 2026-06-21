package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class webdrivermethods
{


        public static void main(String[] args) {
            WebDriver driver = new ChromeDriver();
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            driver.manage().window().maximize();
            System.out.println(driver.getCurrentUrl());
            System.out.println(driver.getPageSource());
            System.out.println(driver.getTitle());

            Boolean a=driver.findElement(By.className("oxd-text oxd-text--h5 orangehrm-login-title")).isDisplayed();
            Boolean b=driver.findElement(By.className("oxd-text oxd-text--h5 orangehrm-login-title")).isEnabled();
            Boolean c=driver.findElement(By.className("oxd-text oxd-text--h5 orangehrm-login-title")).isSelected();



        }      }