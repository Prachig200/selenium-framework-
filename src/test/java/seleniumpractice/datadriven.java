package seleniumpractice;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class datadriven
{

        public static void main(String[] args) throws Exception {
            String path = System.getProperty("user.dir")
                    + "\\testData\\TestData.xlsx";
            System.out.println(path);
            FileInputStream fis = new FileInputStream(path);

            Workbook wb = new XSSFWorkbook(fis);

            Sheet sheet = wb.getSheet("Sheet1");

            int rows = sheet.getLastRowNum();

            WebDriver driver = new ChromeDriver();

            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));

            for (int r = 1; r <= rows; r++) {

                String username =
                        sheet.getRow(r).getCell(0).toString();

                String password =
                        sheet.getRow(r).getCell(1).toString();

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

                // Verify Login
                boolean status;

                try {
                    status = driver.findElement(
                                    By.xpath("//h6[text()='Dashboard']"))
                            .isDisplayed();
                } catch (Exception e) {
                    status = false;
                }

                // Write PASS/FAIL into Excel
                Cell resultCell;

                if (sheet.getRow(r).getCell(2) == null) {
                    resultCell = sheet.getRow(r).createCell(2);
                } else {
                    resultCell = sheet.getRow(r).getCell(2);
                }

                if (status) {

                    resultCell.setCellValue("PASS");

                    // Logout before next iteration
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

            FileOutputStream fos =
                    new FileOutputStream("TestData.xlsx");

            wb.write(fos);

            fos.close();
            wb.close();

            driver.quit();

            System.out.println("Execution Completed");
        }
    }
