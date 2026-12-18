package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object cho tính năng Tạo và Quản lý danh bạ liên hệ (Create Contacts)
 */
public class ContactsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By contactsTabBtn = By.id("contactsTabBtn");
    private final By contactNameInput = By.id("contactName");
    private final By contactEmailInput = By.id("contactEmail");
    private final By contactPhoneInput = By.id("contactPhone");
    private final By saveContactBtn = By.id("saveContactBtn");
    private final By contactsBody = By.id("contactsBody");
    private final By toastMessage = By.id("toast");

    public ContactsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openContactsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(contactsTabBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(contactNameInput));
    }

    public void createContact(String name, String email, String phone) {
        driver.findElement(contactNameInput).sendKeys(name);
        driver.findElement(contactEmailInput).sendKeys(email);
        driver.findElement(contactPhoneInput).sendKeys(phone);
        driver.findElement(saveContactBtn).click();
    }

    public boolean isContactCreatedInTable(String name) {
        WebElement tbody = wait.until(ExpectedConditions.visibilityOfElementLocated(contactsBody));
        return tbody.getText().contains(name);
    }
}
