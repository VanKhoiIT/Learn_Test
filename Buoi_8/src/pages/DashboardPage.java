package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 8 - PAGE OBJECT: DASHBOARD & NAVIGATION
 * ==============================================================================
 */
public class DashboardPage extends BasePage {

    private final By headerTitle = By.xpath("//h6[contains(@class,'oxd-topbar-header-breadcrumb-module')]");
    private final By userDropdown = By.xpath("//span[@class='oxd-userdropdown-tab']");
    private final By logoutLink = By.xpath("//a[normalize-space()='Logout']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderTitle() {
        return getText(headerTitle);
    }

    public void navigateToMenu(String menuName) {
        click(By.xpath("//span[normalize-space()='" + menuName + "']"));
    }

    public void logout() {
        click(userDropdown);
        click(logoutLink);
    }

    public boolean isDashboardLoaded() {
        return isDisplayed(userDropdown);
    }
}
