package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.ProductDetailPage;
import pages.ProductsPage;

/**
 * ==============================================================================
 * TỔNG HỢP - CHỨC NĂNG 2: ALL PRODUCTS & PRODUCT DETAIL PAGE
 * Kiến trúc: Page Object Model (POM) + Cấu hình từ config.properties (Buổi 9)
 * ==============================================================================
 */
public class ProductDetailTest extends BaseTest {

    @Test(priority = 1, description = "Xác minh danh sách All Products và đầy đủ chi tiết sản phẩm trên Product Detail Page")
    public void testVerifyAllProductsAndProductDetail() throws InterruptedException {
        System.out.println(">>> [TEST 2] Kiểm thử All Products & Product Detail Page...");

        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        ProductDetailPage detailPage = new ProductDetailPage(driver);

        // 1. Mở trang chủ và xác minh
        homePage.open(baseUrl);
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Trang chủ phải hiển thị!");
        // Thread.sleep(1000);

        // 2. Click vào menu Products
        homePage.clickProducts();
        // Thread.sleep(1500);

        // 3. Xác minh đang ở trang ALL PRODUCTS và danh sách sản phẩm hiển thị
        Assert.assertTrue(productsPage.isAllProductsHeadingVisible(), "Tiêu đề 'ALL PRODUCTS' phải hiển thị!");
        int totalProducts = productsPage.getProductCount();
        System.out.println("+ Tổng số sản phẩm hiển thị trên trang All Products: " + totalProducts);
        Assert.assertTrue(totalProducts > 0, "Danh sách sản phẩm phải có ít nhất 1 sản phẩm!");
        // Thread.sleep(1500);

        // 4. Click vào 'View Product' của sản phẩm đầu tiên
        productsPage.clickFirstViewProduct();
        // Thread.sleep(1500);

        // 5. Xác minh đã chuyển sang trang chi tiết sản phẩm
        Assert.assertTrue(driver.getCurrentUrl().contains("/product_details/"), "URL phải là trang chi tiết sản phẩm!");

        // 6. Xác minh tất cả thông tin chi tiết của sản phẩm đều xuất hiện
        Assert.assertTrue(detailPage.isProductNameVisible(), "Tên sản phẩm phải hiển thị!");
        Assert.assertTrue(detailPage.isCategoryVisible(), "Danh mục (Category) phải hiển thị!");
        Assert.assertTrue(detailPage.isPriceVisible(), "Giá sản phẩm (Price) phải hiển thị!");
        Assert.assertTrue(detailPage.isAvailabilityVisible(), "Tình trạng kho (Availability) phải hiển thị!");
        Assert.assertTrue(detailPage.isConditionVisible(), "Tình trạng hàng (Condition) phải hiển thị!");
        Assert.assertTrue(detailPage.isBrandVisible(), "Thương hiệu (Brand) phải hiển thị!");

        System.out.println("----------------------------------------------------------");
        System.out.println("=> Product Name : " + detailPage.getProductName());
        System.out.println("=> " + detailPage.getCategory());
        System.out.println("=> Price        : " + detailPage.getPrice());
        System.out.println("=> " + detailPage.getAvailability());
        System.out.println("=> " + detailPage.getCondition());
        System.out.println("=> " + detailPage.getBrand());
        System.out.println("----------------------------------------------------------");

        // Thread.sleep(2000);
        System.out.println("=> PASSED: Tất cả sản phẩm và thông tin chi tiết sản phẩm đều hiển thị đầy đủ!");
    }
}
