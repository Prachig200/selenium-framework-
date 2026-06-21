package seleniumpractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Browsercommands
{
    public static void main(String[] args)  {
        WebDriver driver=new ChromeDriver();
        //driver.get("https://demo.nopcommerce.com/");
        driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        //driver.navigate().back();
        driver.navigate().refresh();
        driver.navigate().forward();

       // driver.close();
    }
}

