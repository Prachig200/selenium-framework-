package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class LogoutTest extends BaseTest {

    @Test
    public void verifyLogout() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password"));

        DashboardPage dashboardPage =
                new DashboardPage(driver);

        dashboardPage.logout();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("login"));
    }
}