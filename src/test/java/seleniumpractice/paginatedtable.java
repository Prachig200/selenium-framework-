package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class paginatedtable {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        // Total pagination links
        List<WebElement> pages =
                driver.findElements(By.xpath("//ul[@id='pagination']//li/a"));

        int totalPages = pages.size();

        System.out.println("Total Pages : " + totalPages);

        for (int p = 1; p <= totalPages; p++) {

            // Click page number
            driver.findElement(
                            By.xpath("//ul[@id='pagination']//li[" + p + "]/a"))
                    .click();

            Thread.sleep(1000);

            // Rows of current page
            int rows = driver.findElements(
                            By.xpath("//table[@id='productTable']//tbody//tr"))
                    .size();

            for (int r = 1; r <= rows; r++) {

                String id = driver.findElement(
                                By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]/td[1]"))
                        .getText();

                String name = driver.findElement(
                                By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]/td[2]"))
                        .getText();

                String price = driver.findElement(
                                By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]/td[3]"))
                        .getText();
                System.out.println(id + "  " + name + "  " + price);
            }
        }

        driver.quit();
    }
}