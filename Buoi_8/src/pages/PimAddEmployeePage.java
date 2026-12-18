package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 8 - PAGE OBJECT: PIM ADD EMPLOYEE
 * Đóng gói chức năng tạo mới hồ sơ nhân sự trong OrangeHRM
 * ==============================================================================
 */
public class PimAddEmployeePage extends BasePage {

    private final By addEmployeeTab = By.xpath("//a[text()='Add Employee']");
    private final By firstNameInput = By.name("firstName");
    private final By middleNameInput = By.name("middleName");
    private final By lastNameInput = By.name("lastName");
    private final By saveButton = By.xpath("//button[@type='submit']");
    private final By employeeProfileHeader = By.xpath("//h6[contains(@class,'oxd-text') and text()='Personal Details']");

    public PimAddEmployeePage(WebDriver driver) {
        super(driver);
    }

    public void openAddEmployeeTab() {
        click(addEmployeeTab);
    }

    public void createEmployee(String firstName, String middleName, String lastName) {
        sendKeys(firstNameInput, firstName);
        if (middleName != null) {
            sendKeys(middleNameInput, middleName);
        }
        sendKeys(lastNameInput, lastName);
        click(saveButton);
    }

    public boolean isProfileCreatedSuccessfully() {
        return isDisplayed(employeeProfileHeader);
    }
}
