package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class statictable {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        int rows=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tr")).size();
        System.out.println(rows);

        int col=driver.findElements(By.xpath("//table[@name=\"BookTable\"]//th")).size();
        System.out.println(col);

        //read the data specific
       String bookname= driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr[5]//td[1]")).getText();
        System.out.println(bookname);

        //read all rows and col
        for(int r=2;r<rows;r++)
        {
            for(int c=1;c<=col;c++)
            {
                String value=driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr["+r+"]//td["+c+"]")).getText();
                System.out.print(value+"\t");
            }
            System.out.println();
        }


    }
}
