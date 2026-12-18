package pages.facebook;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import base.BasePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 10 - FACEBOOK REGISTER PAGE
 * Đóng gói toàn bộ quy trình Tạo tài khoản mới / Đăng ký tài khoản Facebook
 * ==============================================================================
 */
public class FacebookRegisterPage extends BasePage {

    // Nút mở form tạo tài khoản mới từ trang chủ
    private final By openRegisterFormBtn = By.xpath("//a[contains(@data-testid,'open-registration-form-button') or contains(text(),'Create new account') or contains(text(),'Tạo tài khoản mới')]");

    // Các trường form đăng ký
    private final By firstNameInput = By.name("firstname");
    private final By lastNameInput = By.name("lastname");
    private final By regEmailInput = By.name("reg_email__");
    private final By regPasswordInput = By.name("reg_passwd__");

    // Dropdown ngày sinh
    private final By daySelect = By.id("day");
    private final By monthSelect = By.id("month");
    private final By yearSelect = By.id("year");

    // Radio giới tính (1 = Nữ, 2 = Nam)
    private final By genderMaleRadio = By.xpath("//input[@name='sex' and @value='2']");
    private final By genderFemaleRadio = By.xpath("//input[@name='sex' and @value='1']");

    // Nút Đăng ký (Sign Up)
    private final By signUpBtn = By.name("websubmit");

    public FacebookRegisterPage(WebDriver driver) {
        super(driver);
    }

    public void openFacebook() {
        driver.get("https://www.facebook.com/");
    }

    public void clickCreateNewAccount() {
        click(openRegisterFormBtn);
    }

    public void fillRegistrationForm(String firstName, String lastName, String email, String password,
                                     String day, String month, String year, String gender) {
        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
        sendKeys(regEmailInput, email);
        sendKeys(regPasswordInput, password);

        // Chọn ngày/tháng/năm sinh bằng Select class
        new Select(waitForVisibility(daySelect)).selectByValue(day);
        new Select(waitForVisibility(monthSelect)).selectByValue(month);
        new Select(waitForVisibility(yearSelect)).selectByValue(year);

        // Chọn giới tính bằng radio button
        if ("Male".equalsIgnoreCase(gender) || "Nam".equalsIgnoreCase(gender)) {
            click(genderMaleRadio);
        } else {
            click(genderFemaleRadio);
        }
    }

    public void submitRegistration() {
        click(signUpBtn);
    }

    public boolean isRegistrationFormDisplayed() {
        return isDisplayed(firstNameInput);
    }
}
