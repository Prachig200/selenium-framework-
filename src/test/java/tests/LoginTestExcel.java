package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utilities.DataProviders;
import utilities.ExcelUtils;

public class LoginTestExcel extends BaseTest {

    private static int excelRow = 1;

    @Test(dataProvider = "LoginData",
            dataProviderClass = DataProviders.class)
    public void verifyLogin(String username,
                            String password)
            throws Exception {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(username, password);

        Thread.sleep(3000);

        String actualUrl =
                driver.getCurrentUrl();

        ExcelUtils excel =
                new ExcelUtils();

        if (actualUrl.contains("dashboard")) {

            excel.writeResult(
                    "Sheet1",
                    excelRow,
                    "Passed");

            System.out.println(
                    username + " -> Passed");

        } else {

            excel.writeResult(
                    "Sheet1",
                    excelRow,
                    "Failed");

            System.out.println(
                    username + " -> Failed");
        }

        excelRow++;

        Assert.assertTrue(
                actualUrl.contains("dashboard"),
                "Login Failed");
    }
}