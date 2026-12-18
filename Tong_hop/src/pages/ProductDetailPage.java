package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

/**
 * PAGE OBJECT: PRODUCT DETAIL PAGE
 * (https://automationexercise.com/product_details/...)
 * Xác minh đầy đủ thông tin chi tiết sản phẩm: Tên, Danh mục, Giá, Tình trạng,
 * Điều kiện, Thương hiệu
 */
public class ProductDetailPage extends BasePage {

    private final By productName = By.xpath("//div[@class='product-information']/h2");
    private final By category = By.xpath("//div[@class='product-information']/p[contains(text(),'Category:')]");
    private final By price = By.xpath("//div[@class='product-information']//span/span");
    private final By availability = By
            .xpath("//div[@class='product-information']/p[b[contains(text(),'Availability:')]]");
    private final By condition = By.xpath("//div[@class='product-information']/p[b[contains(text(),'Condition:')]]");
    private final By brand = By.xpath("//div[@class='product-information']/p[b[contains(text(),'Brand:')]]");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductNameVisible() {
        return isDisplayed(productName);
    }

    public boolean isCategoryVisible() {
        return isDisplayed(category);
    }

    public boolean isPriceVisible() {
        return isDisplayed(price);
    }

    public boolean isAvailabilityVisible() {
        return isDisplayed(availability);
    }

    public boolean isConditionVisible() {
        return isDisplayed(condition);
    }

    public boolean isBrandVisible() {
        return isDisplayed(brand);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getCategory() {
        return getText(category);
    }

    public String getPrice() {
        return getText(price);
    }

    public String getAvailability() {
        return getText(availability);
    }

    public String getCondition() {
        return getText(condition);
    }

    public String getBrand() {
        return getText(brand);
    }
}
