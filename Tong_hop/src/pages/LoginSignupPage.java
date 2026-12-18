package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * PAGE OBJECT: LOGIN / SIGNUP PAGE (https://automationexercise.com/login)
 * Quản lý khu vực Đăng ký (New User Signup!) và Đăng nhập (Login to your account)
 */
public class LoginSignupPage extends BasePage {

    // Khu vực Signup
    private final By newUserSignupHeading = By.xpath("//h2[text()='New User Signup!']");
    private final By signupNameInput = By.xpath("//input[@data-qa='signup-name']");
    private final By signupEmailInput = By.xpath("//input[@data-qa='signup-email']");
    private final By signupButton = By.xpath("//button[@data-qa='signup-button']");

    // Khu vực Login
    private final By loginHeading = By.xpath("//h2[text()='Login to your account']");
    private final By loginEmailInput = By.xpath("//input[@data-qa='login-email']");
    private final By loginPasswordInput = By.xpath("//input[@data-qa='login-password']");
    private final By loginButton = By.xpath("//button[@data-qa='login-button']");
    private final By loginErrorMessage = By.xpath("//form[@action='/login']/p");

    public LoginSignupPage(WebDriver driver) {
        super(driver);
    }

    public boolean isNewUserSignupVisible() {
        return isDisplayed(newUserSignupHeading);
    }

    public boolean isLoginHeadingVisible() {
        return isDisplayed(loginHeading);
    }

    public void enterSignupInfo(String name, String email) {
        sendKeys(signupNameInput, name);
        sendKeys(signupEmailInput, email);
    }

    public void clickSignupButton() {
        removeAdsIfPresent();
        jsClick(signupButton);
    }

    public void enterLoginInfo(String email, String password) {
        sendKeys(loginEmailInput, email);
        sendKeys(loginPasswordInput, password);
    }

    public void clickLoginButton() {
        removeAdsIfPresent();
        jsClick(loginButton);
    }

    public String getLoginErrorMessage() {
        return getText(loginErrorMessage);
    }
}
