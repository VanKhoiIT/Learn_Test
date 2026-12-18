package pages.orangehrm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 10 - ORANGEHRM LOGIN PAGE
 * ==============================================================================
 */
public class OrangeHrmLoginPage extends BasePage {

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By submitButton = By.xpath("//button[@type='submit']");

    public OrangeHrmLoginPage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
    }

    public void login(String username, String password) {
        sendKeys(usernameInput, username);
        sendKeys(passwordInput, password);
        click(submitButton);
    }
}
