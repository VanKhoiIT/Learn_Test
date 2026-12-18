package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * PAGE OBJECT: SIGNUP FORM PAGE (https://automationexercise.com/signup)
 * Quản lý biểu mẫu điền thông tin tài khoản và xác nhận tạo tài khoản thành công
 */
public class SignupFormPage extends BasePage {

    private final By enterAccountInfoHeading = By.xpath("//b[text()='Enter Account Information']");
    private final By titleMrRadio = By.id("id_gender1");
    private final By passwordInput = By.id("password");
    private final By dayDropdown = By.id("days");
    private final By monthDropdown = By.id("months");
    private final By yearDropdown = By.id("years");

    private final By firstNameInput = By.id("first_name");
    private final By lastNameInput = By.id("last_name");
    private final By companyInput = By.id("company");
    private final By addressInput = By.id("address1");
    private final By countryDropdown = By.id("country");
    private final By stateInput = By.id("state");
    private final By cityInput = By.id("city");
    private final By zipcodeInput = By.id("zipcode");
    private final By mobileNumberInput = By.id("mobile_number");

    private final By createAccountButton = By.xpath("//button[@data-qa='create-account']");
    private final By accountCreatedHeading = By.xpath("//h2[@data-qa='account-created']");
    private final By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public SignupFormPage(WebDriver driver) {
        super(driver);
    }

    public boolean isEnterAccountInfoVisible() {
        return isDisplayed(enterAccountInfoHeading);
    }

    public void fillAccountInformation(String password, String day, String month, String year,
            String firstName, String lastName, String company, String address,
            String country, String state, String city, String zipcode, String mobile) {
        removeAdsIfPresent();
        jsClick(titleMrRadio);
        sendKeys(passwordInput, password);
        selectByVisibleText(dayDropdown, day);
        selectByVisibleText(monthDropdown, month);
        selectByVisibleText(yearDropdown, year);

        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
        sendKeys(companyInput, company);
        sendKeys(addressInput, address);
        selectByVisibleText(countryDropdown, country);
        sendKeys(stateInput, state);
        sendKeys(cityInput, city);
        sendKeys(zipcodeInput, zipcode);
        sendKeys(mobileNumberInput, mobile);
    }

    public void clickCreateAccount() {
        removeAdsIfPresent();
        jsClick(createAccountButton);
    }

    public boolean isAccountCreatedVisible() {
        return isDisplayed(accountCreatedHeading);
    }

    public void clickContinue() {
        removeAdsIfPresent();
        jsClick(continueButton);
        if (driver.getCurrentUrl().contains("#google_vignette")) {
            driver.get("https://automationexercise.com/");
        }
    }
}

