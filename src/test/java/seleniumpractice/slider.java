package seleniumpractice;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class slider {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        Thread.sleep(5000);
        Actions abc = new Actions(driver);

        //min slider
        WebElement min=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]")); //974,2024
        System.out.println(min.getLocation());
        Thread.sleep(2000);
        abc.dragAndDropBy(min,400,2024).perform();
        System.out.println(min.getLocation());

        //max slider
        WebElement max=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]")); //974,2024
        System.out.println(min.getLocation());
        Thread.sleep(2000);
        abc.dragAndDropBy(max,400,2024).perform();
        System.out.println(min.getLocation());

        //keyboradactions
        //ctrl+a
        abc.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();

        //ctrl+c
        abc.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();

        //TAB
        abc.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();

        //control+link
        WebElement reg=driver.findElement(By.xpath("abc"));
        abc.keyDown(Keys.CONTROL).click(reg).keyUp(Keys.CONTROL).perform();

        //new window
        driver.get("https://url");
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://differenturl");


    }
}