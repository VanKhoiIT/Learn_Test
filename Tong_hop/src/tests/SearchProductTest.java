package tests;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.ProductsPage;
import utils.ConfigReader;

/**
 * ==============================================================================
 * TỔNG HỢP - CHỨC NĂNG 3: TÌM KIẾM SẢN PHẨM (SEARCH PRODUCT)
 * - Đọc từ khóa tìm kiếm từ config.properties (Buổi 9)
 * - Bao gồm cả Positive Test và Negative Test (từ khóa không tồn tại) giống Buổi 8
 * ==============================================================================
 */
public class SearchProductTest extends BaseTest {

    @Test(priority = 1, description = "Positive Test: Tìm kiếm sản phẩm với từ khóa hợp lệ")
    public void testSearchProduct() throws InterruptedException {
        System.out.println(">>> [TEST 3A - POSITIVE] Kiểm thử tìm kiếm sản phẩm hợp lệ...");

        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        String keyword = ConfigReader.getProperty("search.keyword", "Top");

        homePage.open(baseUrl);
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Trang chủ phải hiển thị!");
        Thread.sleep(1000);

        homePage.clickProducts();
        Assert.assertTrue(productsPage.isAllProductsHeadingVisible(), "Tiêu đề 'ALL PRODUCTS' phải hiển thị!");
        Thread.sleep(1500);

        productsPage.searchProduct(keyword);
        System.out.println("+ Đã tìm kiếm với từ khóa: '" + keyword + "'");
        Thread.sleep(1500);

        Assert.assertTrue(productsPage.isSearchedProductsHeadingVisible(), "Tiêu đề 'SEARCHED PRODUCTS' phải hiển thị!");

        List<String> productNames = productsPage.getDisplayedProductNames();
        System.out.println("+ Số sản phẩm tìm thấy: " + productNames.size());
        Assert.assertTrue(productNames.size() > 0, "Phải tìm thấy ít nhất 1 sản phẩm cho từ khóa '" + keyword + "'!");

        System.out.println("----------------------------------------------------------");
        for (int i = 0; i < productNames.size(); i++) {
            System.out.println("  [" + (i + 1) + "] " + productNames.get(i));
        }
        System.out.println("----------------------------------------------------------");

        Thread.sleep(1500);
        System.out.println("=> PASSED: Tìm kiếm sản phẩm hợp lệ thành công!");
    }

    @Test(priority = 2, description = "Negative Test (Buổi 8): Tìm kiếm sản phẩm với từ khóa không tồn tại")
    public void testSearchNonExistentProduct() throws InterruptedException {
        System.out.println(">>> [TEST 3B - NEGATIVE] Kiểm thử tìm kiếm từ khóa không tồn tại...");

        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        String invalidKeyword = ConfigReader.getProperty("search.invalidKeyword", "KhongTonTaiXYZ123");

        homePage.open(baseUrl);
        homePage.clickProducts();

        productsPage.searchProduct(invalidKeyword);
        System.out.println("+ Đã tìm kiếm với từ khóa không tồn tại: '" + invalidKeyword + "'");
        Thread.sleep(1500);

        Assert.assertTrue(productsPage.isSearchedProductsHeadingVisible(), "Tiêu đề 'SEARCHED PRODUCTS' phải hiển thị!");
        List<String> productNames = productsPage.getDisplayedProductNames();
        System.out.println("+ Số sản phẩm trả về: " + productNames.size());
        Assert.assertEquals(productNames.size(), 0, "Không được có sản phẩm nào khớp với từ khóa ảo!");

        System.out.println("=> PASSED: Xác nhận không có sản phẩm trả về cho từ khóa không tồn tại!");
    }
}
