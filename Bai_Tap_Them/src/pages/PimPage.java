package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import base.BasePage;

/**
 * PAGE OBJECT: PIM PAGE (ORANGEHRM)
 * Quản lý chức năng + Add và Search trong mục Employee List của trang PIM
 */
public class PimPage extends BasePage {

    // Menu & Tab điều hướng
    private final By pimMenu = By.xpath("//span[normalize-space()='PIM']");
    private final By employeeListTab = By.xpath("//a[normalize-space()='Employee List']");

    // Chức năng + Add trong Employee List
    private final By addButton = By.xpath("//button[normalize-space()='Add']");
    private final By firstNameInput = By.name("firstName");
    private final By middleNameInput = By.name("middleName");
    private final By lastNameInput = By.name("lastName");
    private final By employeeIdInput = By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div//input");
    private final By saveButton = By.xpath("//button[@type='submit']");
    private final By personalDetailsHeading = By.xpath("//h6[text()='Personal Details']");

    // Chức năng Search trong Employee List
    private final By searchEmployeeNameInput = By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div//input");
    private final By searchButton = By.xpath("//button[@type='submit']");
    private final By tableRows = By.xpath("//div[@class='oxd-table-body']//div[@role='row']");

    public PimPage(WebDriver driver) {
        super(driver);
    }

    public void openPimMenu() {
        click(pimMenu);
    }

    public void openEmployeeList() {
        click(employeeListTab);
    }

    public void clickAddButton() {
        click(addButton);
    }

    /**
     * Nhập thông tin nhân viên mới, đọc lại Employee Id tự sinh và bấm Save
     */
    public String fillAndSaveNewEmployee(String firstName, String middleName, String lastName) {
        sendKeys(firstNameInput, firstName);
        if (middleName != null && !middleName.isEmpty()) {
            sendKeys(middleNameInput, middleName);
        }
        sendKeys(lastNameInput, lastName);
        String employeeId = getAttribute(employeeIdInput, "value").trim();
        click(saveButton);
        return employeeId;
    }

    public boolean isPersonalDetailsDisplayed() {
        return isDisplayed(personalDetailsHeading);
    }

    /**
     * Tìm kiếm nhân viên trong Employee List theo Employee Id và tên
     */
    public void searchEmployee(String employeeName, String employeeId) {
        if (employeeName != null && !employeeName.isEmpty()) {
            sendKeys(searchEmployeeNameInput, employeeName);
        }
        if (employeeId != null && !employeeId.isEmpty()) {
            sendKeys(employeeIdInput, employeeId);
        }
        click(searchButton);
    }

    public int getSearchResultCount() {
        waitForVisibility(tableRows);
        return findElements(tableRows).size();
    }

    public String getFirstResultRowText() {
        waitForVisibility(tableRows);
        List<WebElement> rows = findElements(tableRows);
        return rows.isEmpty() ? "" : rows.get(0).getText();
    }
}

