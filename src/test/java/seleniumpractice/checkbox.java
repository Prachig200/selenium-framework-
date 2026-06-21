package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class checkbox {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        //select checkbox
        driver.findElement(By.className("username")).click();

        //deselect
        driver.findElement(By.className("username")).click();

        //select all checkbox
        List<WebElement> checkbox=driver.findElements(By.xpath("abc"));
        for(WebElement chk:checkbox)

        {
            chk.click();
        }

        //deselect all checkbox
        for(int i=0;i<checkbox.size();i++)
        {
            if(checkbox.get(i).isSelected())
                checkbox.get(i).click();
        }
    }
}