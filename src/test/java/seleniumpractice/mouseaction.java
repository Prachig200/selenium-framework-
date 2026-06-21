package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class mouseaction {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        Thread.sleep(5000);
        Actions abc =new Actions(driver);
        /*
       WebElement a= driver.findElement(By.className("dropbtn"));
        WebElement b=driver.findElement(By.xpath("//*[@id=\"HTML3\"]/div[1]/div/div/a[1]"));


        abc.moveToElement(a).moveToElement(b).click().build().perform();

        //abc.contextClick();
        //abc.doubleClick();
        */
        //drag and drop
        WebElement x=driver.findElement(By.xpath("//*[@id=\"draggable\"]/p"));
        WebElement y=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));

        abc.dragAndDrop(x,y).build().perform();



    }
}