package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 8 - PAGE OBJECT: MY INFO (PERSONAL DETAILS)
 * Đóng gói việc xem và cập nhật thông tin cá nhân
 * ==============================================================================
 */
public class MyInfoPage extends BasePage {

    private final By firstNameInput = By.name("firstName");
    private final By lastNameInput = By.name("lastName");
    private final By employeeIdInput = By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div//input");
    private final By otherIdInput = By.xpath("//label[text()='Other Id']/parent::div/following-sibling::div//input");
    private final By saveButton = By.xpath("(//button[@type='submit'])[1]");
    private final By successToast = By.xpath("//div[contains(@class,'oxd-toast-content--success')]");

    public MyInfoPage(WebDriver driver) {
        super(driver);
    }

    public String getFullName() {
        return (getAttribute(firstNameInput, "value") + " " + getAttribute(lastNameInput, "value")).trim();
    }

    public String getEmployeeId() {
        return getAttribute(employeeIdInput, "value");
    }

    public void updateOtherId(String newId) {
        sendKeys(otherIdInput, newId);
        click(saveButton);
    }

    public boolean isSuccessToastDisplayed() {
        return isDisplayed(successToast);
    }
}
