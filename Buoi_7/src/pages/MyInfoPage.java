package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * PAGE OBJECT: MY INFO PAGE (ORANGEHRM)
 * Đóng gói trích xuất thông tin cá nhân Personal Details
 * ==============================================================================
 */
public class MyInfoPage extends BasePage {

    private final By firstNameInput = By.name("firstName");
    private final By lastNameInput = By.name("lastName");
    private final By employeeIdInput = By
            .xpath("//label[text()='Employee Id']/parent::div/following-sibling::div//input");

    public MyInfoPage(WebDriver driver) {
        super(driver);
    }

    public String getEmployeeFullName() {
        String first = getAttribute(firstNameInput, "value");
        String last = getAttribute(lastNameInput, "value");
        return (first + " " + last).trim();
    }

    public String getEmployeeId() {
        return getAttribute(employeeIdInput, "value");
    }
}
