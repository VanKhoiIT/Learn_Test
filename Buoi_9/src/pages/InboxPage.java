package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object cho tính năng Hộp thư đến và Đọc thư (Receiving an email)
 */
public class InboxPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By inboxTabBtn = By.id("inboxTabBtn");
    private final By emailRows = By.className("email-row");
    private final By detailSection = By.id("emailDetailSection");
    private final By detailSubject = By.id("detailSubject");
    private final By detailContent = By.id("detailContent");

    public InboxPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openInboxTab() {
        wait.until(ExpectedConditions.elementToBeClickable(inboxTabBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailRows));
    }

    public void clickFirstEmail() {
        WebElement firstRow = wait.until(ExpectedConditions.elementToBeClickable(emailRows));
        firstRow.click();
    }

    public boolean isEmailDetailDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(detailSection)).isDisplayed();
    }

    public String getDetailSubject() {
        return driver.findElement(detailSubject).getText();
    }

    public String getDetailContent() {
        return driver.findElement(detailContent).getText();
    }
}
