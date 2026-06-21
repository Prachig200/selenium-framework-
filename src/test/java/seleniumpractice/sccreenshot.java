package seleniumpractice;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

public class sccreenshot {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        //approch1 fullpage
        TakesScreenshot ts=(TakesScreenshot)driver;
        File sourcefile =ts.getScreenshotAs(OutputType.FILE);
        File targetfile=new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
        sourcefile.renameTo(targetfile);

        //specificsection
        WebElement ab=driver.findElement(By.xpath("abc"));
        File sourcefile1 =ab.getScreenshotAs(OutputType.FILE);
        File targetfile1=new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
        sourcefile.renameTo(targetfile);

        //specificelement
        WebElement xy=driver.findElement(By.xpath("abc"));
        File sourcefile2= xy.getScreenshotAs(OutputType.FILE);
        File targetfile2=new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
        sourcefile.renameTo(targetfile);
    }
}