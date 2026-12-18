package pages;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object cho tính năng Soạn thư (Compose Email) & Đính kèm tệp tin
 */
public class ComposeEmailPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By composeTabBtn = By.id("composeTabBtn");
    private final By emailToInput = By.id("emailTo");
    private final By emailSubjectInput = By.id("emailSubject");
    private final By emailBodyInput = By.id("emailBody");
    private final By fileUploadInput = By.id("fileUpload");
    private final By sendBtn = By.id("sendBtn");
    private final By sendStatus = By.id("sendStatus");

    public ComposeEmailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openComposeTab() {
        wait.until(ExpectedConditions.elementToBeClickable(composeTabBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailToInput));
    }

    public void composeEmail(String recipient, String subject, String body, String attachmentRelativePath) {
        WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(emailToInput));
        to.clear();
        to.sendKeys(recipient);

        WebElement sub = driver.findElement(emailSubjectInput);
        sub.clear();
        sub.sendKeys(subject);

        WebElement b = driver.findElement(emailBodyInput);
        b.clear();
        b.sendKeys(body);

        // Đính kèm file nếu có
        if (attachmentRelativePath != null && !attachmentRelativePath.isEmpty()) {
            File attachFile = new File(attachmentRelativePath);
            if (attachFile.exists()) {
                driver.findElement(fileUploadInput).sendKeys(attachFile.getAbsolutePath());
            }
        }

        // Bấm nút Send
        driver.findElement(sendBtn).click();
    }

    public boolean isSendSuccessToastDisplayed() {
        WebElement status = wait.until(ExpectedConditions.visibilityOfElementLocated(sendStatus));
        return status.getText().contains("Message sent") || status.getText().contains("thành công");
    }
}
