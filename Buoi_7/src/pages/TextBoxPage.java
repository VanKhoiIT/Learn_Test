package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * PAGE OBJECT: TEXT BOX PAGE (DEMOQA)
 * Đóng gói toàn bộ form nhập liệu Text Box và kết quả xác thực
 * ==============================================================================
 */
public class TextBoxPage extends BasePage {

    // 1. Locators
    private final By userName = By.id("userName");
    private final By userEmail = By.id("userEmail");
    private final By currentAddress = By.id("currentAddress");
    private final By permanentAddress = By.id("permanentAddress");
    private final By submitButton = By.id("submit");

    // Output Locators
    private final By outputName = By.id("name");
    private final By outputEmail = By.id("email");
    private final By outputCurrentAddress = By.xpath("//p[@id='currentAddress']");
    private final By outputPermanentAddress = By.xpath("//p[@id='permanentAddress']");

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/text-box");
        // Xóa quảng cáo cố định nếu có
        js.executeScript("var b = document.getElementById('fixedban'); if(b) b.remove();");
    }

    public void fillForm(String name, String email, String curAddr, String permAddr) {
        sendKeys(userName, name);
        sendKeys(userEmail, email);
        sendKeys(currentAddress, curAddr);
        sendKeys(permanentAddress, permAddr);
    }

    public void clickSubmit() {
        js.executeScript("var b = document.getElementById('fixedban'); if(b) b.remove();");
        scrollToElement(submitButton);
        jsClick(submitButton);
    }

    public String getOutputName() {
        return getText(outputName);
    }

    public String getOutputEmail() {
        return getText(outputEmail);
    }

    public String getOutputCurrentAddress() {
        return getText(outputCurrentAddress);
    }

    public String getOutputPermanentAddress() {
        return getText(outputPermanentAddress);
    }
}
