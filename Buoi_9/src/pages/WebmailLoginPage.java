package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object cho màn hình Đăng nhập Webmail / Gmail AUT
 */
public class WebmailLoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("loginBtn");
    private final By logoutButton = By.id("logoutBtn");
    private final By userLabel = By.id("currentUserLabel");

    public WebmailLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open(String url) {
        driver.get(url);
    }

    public void login(String username, String password) {
        WebElement u = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        u.clear();
        u.sendKeys(username);

        WebElement p = driver.findElement(passwordInput);
        p.clear();
        p.sendKeys(password);

        driver.findElement(loginButton).click();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
    }

    public String getCurrentUser() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(userLabel)).getText();
    }
}
