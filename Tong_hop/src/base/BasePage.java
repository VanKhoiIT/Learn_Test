package base;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Lớp BasePage là lớp cha cho tất cả các Page Object theo mô hình POM (giống Bài 7).
 * Đóng gói các hàm tương tác WebElement kèm Explicit Wait và JavascriptExecutor.
 */
public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected JavascriptExecutor js;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void click(By locator) {
        waitForClickable(locator).click();
    }

    public void jsClick(By locator) {
        WebElement element = waitForVisibility(locator);
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        js.executeScript("arguments[0].click();", element);
    }

    public void sendKeys(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    public void selectByVisibleText(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    public String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    public void scrollToElement(By locator) {
        WebElement element = waitForVisibility(locator);
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    /**
     * Ẩn các khung quảng cáo Google Ads nếu xuất hiện che nút bấm trên automationexercise.com
     */
    public void removeAdsIfPresent() {
        try {
            js.executeScript(
                "document.querySelectorAll('iframe[id^=\"aswift\"], ins.adsbygoogle, #ad_position_box').forEach(e => e.remove());"
            );
        } catch (Exception ignored) {
        }
    }
}

