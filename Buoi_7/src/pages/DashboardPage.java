package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * PAGE OBJECT: DASHBOARD PAGE (ORANGEHRM)
 * Đóng gói Locators và Hành động trên màn hình Dashboard và Menu điều hướng
 * ==============================================================================
 */
public class DashboardPage extends BasePage {

    // 1. Locators
    private final By dashboardHeading = By.xpath("//h6[contains(@class,'oxd-topbar-header-breadcrumb-module')]");
    private final By userDropdown = By.xpath("//span[@class='oxd-userdropdown-tab']");
    private final By logoutLink = By.xpath("//a[normalize-space()='Logout']");

    // Dynamic Locator helper cho Side Menu
    private By getMenuLocator(String menuName) {
        return By.xpath("//span[normalize-space()='" + menuName + "']");
    }

    // 2. Constructor
    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    // 3. Actions
    public String getHeadingText() {
        return getText(dashboardHeading);
    }

    public void clickMenu(String menuName) {
        click(getMenuLocator(menuName));
    }

    public void clickMaintenance() {
        click(getMenuLocator("Maintenance"));
    }

    public void clickMyInfo() {
        click(getMenuLocator("My Info"));
    }

    public void clickAdmin() {
        click(getMenuLocator("Admin"));
    }

    public void logout() {
        click(userDropdown);
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
        click(logoutLink);
    }

    public boolean isUserDropdownDisplayed() {
        return isDisplayed(userDropdown);
    }
}
