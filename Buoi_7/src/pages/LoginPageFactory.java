package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 7 - PHẦN MỞ RỘNG: MÔ HÌNH PAGE FACTORY
 * Ứng dụng Annotation @FindBy và PageFactory.initElements()
 * để tự động tiêm đối tượng WebElement khi khởi tạo Page Object.
 * ==============================================================================
 */
public class LoginPageFactory {

    private WebDriver driver;

    // 1. Khai báo phần tử qua @FindBy
    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    // 2. Constructor sử dụng PageFactory.initElements
    public LoginPageFactory(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // 3. Actions
    public void open(String url) {
        driver.get(url);
    }

    public void loginWithPageFactory(String user, String pass) {
        usernameInput.clear();
        usernameInput.sendKeys(user);

        passwordInput.clear();
        passwordInput.sendKeys(pass);

        loginButton.click();
    }

    public boolean isLoginButtonPresent() {
        return loginButton.isDisplayed();
    }
}
