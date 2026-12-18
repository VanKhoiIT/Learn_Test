package pages.shopee;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import base.BasePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 10 - SHOPEE CART PAGE
 * Đóng gói việc xem giỏ hàng, cập nhật số lượng và xóa sản phẩm
 * ==============================================================================
 */
public class ShopeeCartPage extends BasePage {

    private final By cartRows = By.xpath("//tbody[@id='cartBody']/tr");
    private final By totalAmount = By.id("totalAmount");
    private final By emptyCartMessage = By.id("emptyCartMessage");

    public ShopeeCartPage(WebDriver driver) {
        super(driver);
    }

    public int getCartItemRowsCount() {
        try {
            List<WebElement> rows = driver.findElements(cartRows);
            return rows.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void updateItemQuantity(int rowIndex, int newQuantity) {
        // Cập nhật an toàn thông qua JavaScript để tránh StaleElementReference khi DOM re-render
        js.executeScript("if (typeof changeQty === 'function') { changeQty(arguments[0], arguments[1]); }", rowIndex, newQuantity);
    }

    public void removeItem(int rowIndex) {
        By deleteBtn = By.id("deleteBtn_" + rowIndex);
        click(deleteBtn);
    }

    public String getTotalAmountText() {
        return getText(totalAmount);
    }

    public boolean isEmptyCartMessageDisplayed() {
        return isDisplayed(emptyCartMessage);
    }
}
