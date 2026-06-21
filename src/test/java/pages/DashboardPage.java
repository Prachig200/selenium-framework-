package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utilities.WaitUtils;

public class DashboardPage extends BasePage {

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
    private WebElement userDropdown;

    @FindBy(linkText = "Logout")
    private WebElement logoutLink;

    public void logout() {

        WaitUtils.waitForElement(driver, userDropdown);
        userDropdown.click();

        WaitUtils.waitForElement(driver, logoutLink);
        logoutLink.click();
    }
}