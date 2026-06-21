package seleniumpractice;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class datadriven2 {

    public static void main(String[] args) throws Exception {

        String path = System.getProperty("user.dir")
                + "\\testData\\TestData.xlsx";

        System.out.println(path);

        FileInputStream fis = new FileInputStream(path);
        Workbook wb = new XSSFWorkbook(fis);
        Sheet sheet = wb.getSheet("Sheet1");

        // Total Rows and Columns
        int rows = sheet.getLastRowNum();
        int cols = sheet.getRow(0).getLastCellNum();

        System.out.println("Total Rows : " + rows);
        System.out.println("Total Columns : " + cols);

        // Create Result header dynamically
        sheet.getRow(0).createCell(cols).setCellValue("Result");

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        for (int r = 1; r <= rows; r++) {

            Row row = sheet.getRow(r);

            // Print all columns dynamically
            for (int c = 0; c < cols; c++) {


                System.out.println();

                // Username and Password
                String username = row.getCell(c).toString();
                String password = row.getCell(c).toString();

                driver.get(
                        "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

                driver.findElement(By.name("username"))
                        .clear();

                driver.findElement(By.name("username"))
                        .sendKeys(username);

                driver.findElement(By.name("password"))
                        .clear();

                driver.findElement(By.name("password"))
                        .sendKeys(password);

                driver.findElement(
                                By.xpath("//button[@type='submit']"))
                        .click();

                Thread.sleep(3000);

                boolean status;

                try {

                    status = driver.findElement(
                                    By.xpath("//h6[text()='Dashboard']"))
                            .isDisplayed();

                } catch (Exception e) {

                    status = false;
                }

                // Result written in last column dynamically
                Cell resultCell = row.createCell(cols);

                if (status) {

                    resultCell.setCellValue("PASS");

                    driver.findElement(
                                    By.xpath("//span[@class='oxd-userdropdown-tab']"))
                            .click();

                    driver.findElement(
                                    By.xpath("//a[text()='Logout']"))
                            .click();

                } else {

                    resultCell.setCellValue("FAIL");
                }
            }

            fis.close();

            FileOutputStream fos = new FileOutputStream(path);

            wb.write(fos);

            fos.close();
            wb.close();

            driver.quit();

            System.out.println("Execution Completed");
        }
    }
}
