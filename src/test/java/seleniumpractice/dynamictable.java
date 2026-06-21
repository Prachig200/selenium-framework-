package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class dynamictable {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        List<WebElement> row=driver.findElements(By.xpath("//table[@id=\"taskTable\"]//tbody//tr"));
        System.out.println(row.size());

        for(int r=1;r<=row.size();r++)
        {
            WebElement name=driver.findElement(By.xpath("//table[@id=\"taskTable\"]//tbody//tr["+r+"]//td[1]"));
            if(name.getText().equals("Chrome"))
            {
                String chrome=driver.findElement(By.xpath("//td[normalize-space()='Chrome']//following-sibling::*[contains(text(),'%')]")).getText();
                System.out.println(chrome);
                String value=driver.findElement(By.xpath("//*[@id=\"displayValues\"]/p[1]/strong")).getText();
                System.out.println(value);
                if(chrome.contains(value))
                {
                    System.out.println("chrome is equal");
                }
                else
                {
                    System.out.println("chrome is not equal");
                }
                break;
            }

        }

    }
}