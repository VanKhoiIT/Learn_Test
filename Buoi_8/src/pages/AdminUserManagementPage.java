package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import base.BasePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 8 - PAGE OBJECT: ADMIN USER MANAGEMENT
 * Đóng gói tính năng tìm kiếm, kiểm tra danh sách tài khoản người dùng
 * ==============================================================================
 */
public class AdminUserManagementPage extends BasePage {

    // Locators cho bộ lọc tìm kiếm
    private final By searchUsernameInput = By.xpath("//label[text()='Username']/parent::div/following-sibling::div//input");
    private final By searchButton = By.xpath("//button[@type='submit']");
    private final By resetButton = By.xpath("//button[normalize-space()='Reset']");

    // Locators kết quả bảng
    private final By tableRows = By.xpath("//div[@class='oxd-table-body']//div[@role='row']");
    private final By firstRowUsername = By.xpath("//div[@class='oxd-table-body']//div[@role='row'][1]//div[@role='cell'][2]");

    public AdminUserManagementPage(WebDriver driver) {
        super(driver);
    }

    public void searchUser(String username) {
        sendKeys(searchUsernameInput, username);
        click(searchButton);
    }

    public void resetSearch() {
        click(resetButton);
    }

    public int getResultsCount() {
        try {
            waitForVisibility(tableRows);
            List<WebElement> rows = driver.findElements(tableRows);
            return rows.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public String getFirstRowUsername() {
        return getText(firstRowUsername);
    }
}
