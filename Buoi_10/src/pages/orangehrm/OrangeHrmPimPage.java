package pages.orangehrm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 10 - ORANGEHRM PIM END-TO-END PAGE
 * Đóng gói quy trình Quản lý nhân sự PIM: Thêm mới, Tìm kiếm, Sửa và Xóa nhân viên
 * ==============================================================================
 */
public class OrangeHrmPimPage extends BasePage {

    // Menu PIM
    private final By pimMenu = By.xpath("//span[normalize-space()='PIM']");

    // Add Employee Elements
    private final By addEmployeeTab = By.xpath("//a[text()='Add Employee']");
    private final By employeeListTab = By.xpath("//a[text()='Employee List']");
    private final By firstNameInput = By.name("firstName");
    private final By lastNameInput = By.name("lastName");
    private final By employeeIdInput = By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div//input");
    private final By saveButton = By.xpath("//button[@type='submit']");
    private final By personalDetailsHeading = By.xpath("//h6[contains(@class,'oxd-text') and text()='Personal Details']");

    // Search Employee Elements
    private final By searchNameInput = By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div//input");
    private final By searchSubmitBtn = By.xpath("//button[@type='submit']");
    private final By resetSearchBtn = By.xpath("//button[normalize-space()='Reset']");
    private final By tableRows = By.xpath("//div[@class='oxd-table-body']//div[@role='row']");
    private final By deleteRowBtn = By.xpath("(//div[@class='oxd-table-body']//button[contains(@class,'oxd-icon-button')])[1]");
    private final By confirmDeleteDialogBtn = By.xpath("//button[contains(@class,'oxd-button--label-danger')]");

    public OrangeHrmPimPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToPim() {
        click(pimMenu);
    }

    public void openAddEmployee() {
        click(addEmployeeTab);
    }

    public void openEmployeeList() {
        click(employeeListTab);
    }

    public void createNewEmployee(String firstName, String lastName) {
        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
        click(saveButton);
    }

    public boolean isPersonalDetailsDisplayed() {
        return isDisplayed(personalDetailsHeading);
    }

    public void searchEmployeeByName(String name) {
        openEmployeeList();
        sendKeys(searchNameInput, name);
        click(searchSubmitBtn);
    }

    public boolean hasSearchResults() {
        return isDisplayed(tableRows);
    }

    public void deleteFirstEmployeeInResults() {
        try {
            if (isDisplayed(deleteRowBtn)) {
                click(deleteRowBtn);
                click(confirmDeleteDialogBtn);
            }
        } catch (Exception ignored) {}
    }
}
