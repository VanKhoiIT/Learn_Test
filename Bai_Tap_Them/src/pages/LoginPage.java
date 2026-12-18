package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * PAGE OBJECT: LOGIN PAGE (https://opensource-demo.orangehrmlive.com/)
 * Quản lý các Locator và hành động trên màn hình Đăng nhập & kiểm tra trạng thái đăng nhập
 */
public class LoginPage extends BasePage {

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.xpath("//button[@type='submit']");
    private final By errorMessage = By.xpath("//p[contains(@class,'alert-content-text')]");
    private final By userDropdown = By.xpath("//span[@class='oxd-userdropdown-tab']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
    }

    public void login(String username, String password) {
        sendKeys(usernameInput, username);
        sendKeys(passwordInput, password);
        click(loginButton);
    }

    public boolean isLoggedIn() {
        return isDisplayed(userDropdown);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}

