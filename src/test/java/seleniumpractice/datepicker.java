package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class datepicker {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        Thread.sleep(5000);
        String year="2025";
        String month="May";
        String date="20";

        driver.findElement(By.xpath("xyz")).click();

        while (true)
        {
            String currentmonth=driver.findElement(By.xpath("abc")).getText();
            String currentyear=driver.findElement(By.xpath("abc")).getText();
            if(currentmonth.equals(month) && currentyear.equals(year))
            {
                break;
            }
            driver.findElement(By.xpath("jkl")).click();//next

            //selectdate
            List<WebElement> alldates=driver.findElements(By.xpath("xyz"));
            for(WebElement dt:alldates)
            {
                if(dt.getText().equals(date))
                {
                    dt.click();
                    break;
                }
            }
        }


    }
}