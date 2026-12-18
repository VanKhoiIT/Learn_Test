package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * PAGE OBJECT: MAINTENANCE PAGE (ORANGEHRM)
 * Đóng gói xác thực mật khẩu Administrator
 * ==============================================================================
 */
public class MaintenancePage extends BasePage {

    private final By passwordInput = By.name("password");
    private final By confirmButton = By.xpath("//button[@type='submit']");
    private final By cancelButton = By.xpath("//button[normalize-space()='Cancel']");

    public MaintenancePage(WebDriver driver) {
        super(driver);
    }

    public void confirmPassword(String password) {
        try {
            if (isDisplayed(passwordInput)) {
                sendKeys(passwordInput, password);
                click(confirmButton);
            }
        } catch (Exception e) {
            System.out.println("Không yêu cầu confirm password hoặc đã xác thực trước đó.");
        }
    }
}
