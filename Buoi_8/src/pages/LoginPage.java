package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 8 - PAGE OBJECT: LOGIN PAGE
 * ==============================================================================
 */
public class LoginPage extends BasePage {

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.xpath("//button[@type='submit']");
    private final By invalidCredentialsAlert = By.xpath("//p[contains(@class,'alert-content-text')]");
    private final By usernameRequiredAlert = By.xpath("//input[@name='username']/parent::div/following-sibling::span");
    private final By passwordRequiredAlert = By.xpath("//input[@name='password']/parent::div/following-sibling::span");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
    }

    public void login(String username, String password) {
        if (username != null && !username.isEmpty()) {
            sendKeys(usernameInput, username);
        }
        if (password != null && !password.isEmpty()) {
            sendKeys(passwordInput, password);
        }
        click(loginButton);
    }

    public String getInvalidCredentialsText() {
        return getText(invalidCredentialsAlert);
    }

    public String getUsernameRequiredText() {
        return getText(usernameRequiredAlert);
    }

    public String getPasswordRequiredText() {
        return getText(passwordRequiredAlert);
    }

    public boolean isLoginButtonDisplayed() {
        return isDisplayed(loginButton);
    }
}
