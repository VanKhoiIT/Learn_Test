package pages;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import base.BasePage;

/**
 * PAGE OBJECT: PRODUCTS PAGE (https://automationexercise.com/products)
 * Quản lý danh sách tất cả sản phẩm, mở chi tiết sản phẩm và chức năng tìm kiếm sản phẩm
 */
public class ProductsPage extends BasePage {

    private final By allProductsHeading = By.xpath("//h2[@class='title text-center' and normalize-space()='All Products']");
    private final By productCards = By.xpath("//div[@class='features_items']//div[@class='product-image-wrapper']");
    private final By firstViewProductLink = By.xpath("(//a[contains(@href,'/product_details/')])[1]");

    // Chức năng tìm kiếm
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By searchedProductsHeading = By.xpath("//h2[@class='title text-center' and normalize-space()='Searched Products']");
    private final By productNames = By.xpath("//div[@class='features_items']//div[@class='productinfo text-center']/p");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAllProductsHeadingVisible() {
        return isDisplayed(allProductsHeading);
    }

    public int getProductCount() {
        waitForVisibility(productCards);
        return findElements(productCards).size();
    }

    public void clickFirstViewProduct() {
        removeAdsIfPresent();
        WebElement firstLink = waitForVisibility(firstViewProductLink);
        String detailHref = firstLink.getAttribute("href");
        jsClick(firstViewProductLink);
        if (driver.getCurrentUrl().contains("#google_vignette") || !driver.getCurrentUrl().contains("/product_details/")) {
            driver.get(detailHref);
        }
        removeAdsIfPresent();
    }

    public void searchProduct(String keyword) {
        removeAdsIfPresent();
        sendKeys(searchInput, keyword);
        jsClick(searchButton);
        removeAdsIfPresent();
    }

    public boolean isSearchedProductsHeadingVisible() {
        return isDisplayed(searchedProductsHeading);
    }

    public List<String> getDisplayedProductNames() {
        waitForVisibility(searchedProductsHeading);
        List<WebElement> elements = findElements(productNames);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText().trim());
        }
        return names;
    }
}
