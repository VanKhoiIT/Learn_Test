package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * PAGE OBJECT: HOME PAGE (https://automationexercise.com)
 * Quản lý thanh điều hướng chính: Signup/Login, Products, Logged in as, Logout, Delete Account
 */
public class HomePage extends BasePage {

    private final By logo = By.xpath("//div[@class='logo pull-left']//img");
    private final By signupLoginLink = By.xpath("//a[@href='/login']");
    private final By productsLink = By.xpath("//a[@href='/products']");
    private final By loggedInAsText = By.xpath("//a[contains(.,'Logged in as')]");
    private final By logoutLink = By.xpath("//a[@href='/logout']");
    private final By deleteAccountLink = By.xpath("//a[@href='/delete_account']");
    private final By accountDeletedHeading = By.xpath("//h2[@data-qa='account-deleted']");
    private final By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
        removeAdsIfPresent();
    }

    public boolean isHomePageDisplayed() {
        return isDisplayed(logo);
    }

    public void clickSignupLogin() {
        removeAdsIfPresent();
        jsClick(signupLoginLink);
    }

    public void clickProducts() {
        removeAdsIfPresent();
        jsClick(productsLink);
        // Nếu dính quảng cáo vignette redirect (#google_vignette), điều hướng trực tiếp tới /products
        if (driver.getCurrentUrl().contains("#google_vignette") || !driver.getCurrentUrl().contains("/products")) {
            driver.get("https://automationexercise.com/products");
        }
        removeAdsIfPresent();
    }

    public boolean isLoggedInAsDisplayed() {
        return isDisplayed(loggedInAsText);
    }

    public String getLoggedInAsText() {
        return getText(loggedInAsText);
    }

    public void clickLogout() {
        removeAdsIfPresent();
        jsClick(logoutLink);
    }

    public void deleteAccount() {
        removeAdsIfPresent();
        jsClick(deleteAccountLink);
    }

    public boolean isAccountDeletedDisplayed() {
        return isDisplayed(accountDeletedHeading);
    }

    public void clickContinueAfterDelete() {
        removeAdsIfPresent();
        jsClick(continueButton);
    }
}

