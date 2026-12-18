package pages.shopee;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 10 - SHOPEE HOME & PRODUCT PAGE
 * Đóng gói việc chọn sản phẩm, chọn biến thể và thêm vào giỏ hàng
 * ==============================================================================
 */
public class ShopeeHomePage extends BasePage {

    // Locators sản phẩm 1 (Đơn lẻ)
    private final By addSingleCartBtn = By.id("addCartBtn1");
    private final By p1Title = By.id("p1Title");

    // Locators sản phẩm 2 (Có biến thể)
    private final By colorWhiteBtn = By.id("colorWhite");
    private final By colorBlackBtn = By.id("colorBlack");
    private final By size40Btn = By.id("size40");
    private final By size41Btn = By.id("size41");
    private final By quantityInput = By.id("p2Quantity");
    private final By addVariationCartBtn = By.id("addCartBtn2");

    // Header Cart Badge & Cart link
    private final By cartIcon = By.id("cartIcon");
    private final By cartCountBadge = By.id("cartCount");
    private final By toast = By.id("toast");

    public ShopeeHomePage(WebDriver driver) {
        super(driver);
    }

    public void open(String url) {
        driver.get(url);
    }

    public void addSingleProductToCart() {
        click(addSingleCartBtn);
    }

    public void addProductWithVariations(String color, String size, int qty) {
        if ("Trắng".equalsIgnoreCase(color)) {
            click(colorWhiteBtn);
        } else if ("Đen".equalsIgnoreCase(color)) {
            click(colorBlackBtn);
        }

        if ("40".equals(size)) {
            click(size40Btn);
        } else if ("41".equals(size)) {
            click(size41Btn);
        }

        sendKeys(quantityInput, String.valueOf(qty));
        click(addVariationCartBtn);
    }

    public int getCartBadgeCount() {
        String text = getText(cartCountBadge);
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void goToCartPage() {
        click(cartIcon);
    }

    public boolean isToastSuccessDisplayed() {
        return isDisplayed(toast);
    }
}
