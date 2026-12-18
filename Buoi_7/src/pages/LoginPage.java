package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * PAGE OBJECT: LOGIN PAGE (ORANGEHRM)
 * Đóng gói tất cả Locators và Hành động trên màn hình Đăng nhập
 * ==============================================================================
 */
public class LoginPage extends BasePage {

    // 1. Locators (Định danh By)
    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.xpath("//button[@type='submit']");
    private final By errorMessage = By.xpath("//p[contains(@class,'alert-content-text')]");
    private final By requiredFieldAlert = By.xpath("//span[contains(@class,'input-field-error-message')]");

    // 2. Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // 3. Actions (Phương thức nghiệp vụ)
    public void open(String url) {
        driver.get(url);
    }

    public void enterUsername(String username) {
        sendKeys(usernameInput, username);
    }

    public void enterPassword(String password) {
        sendKeys(passwordInput, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isLoginButtonDisplayed() {
        return isDisplayed(loginButton);
    }
}
