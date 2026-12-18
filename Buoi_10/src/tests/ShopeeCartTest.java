package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.shopee.ShopeeCartPage;
import pages.shopee.ShopeeHomePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 10 - TÍNH NĂNG 1: SHOPEE VIỆT NAM (THÊM VÀO GIỎ HÀNG)
 * Đề bài:
 * - Shopee Việt Nam | Mua và Bán Trên Ứng Dụng Di Động Hoặc Website
 * - Test chức năng Thêm vào giỏ hàng với 3 test cases:
 *   1. Test case 1: Thêm một sản phẩm đơn lẻ vào giỏ hàng
 *   2. Test case 2: Thêm sản phẩm có biến thể (Màu sắc, Kích cỡ, Số lượng)
 *   3. Test case 3: Cập nhật số lượng và xóa sản phẩm trong giỏ hàng
 * ==============================================================================
 */
public class ShopeeCartTest extends BaseTest {

    @Test(priority = 1, description = "Test case 1: Thêm sản phẩm đơn lẻ vào giỏ hàng Shopee")
    public void testAddSingleProductToCart() throws InterruptedException {
        System.out.println(">>> [BÀI 10 - SHOPEE TC1] Thêm sản phẩm đơn lẻ vào giỏ hàng...");

        ShopeeHomePage homePage = new ShopeeHomePage(driver);
        homePage.open(shopeeUrl);

        int countBefore = homePage.getCartBadgeCount();
        System.out.println("+ Số lượng badge giỏ hàng ban đầu: " + countBefore);

        // Thêm Áo Thun Cotton Basic vào giỏ
        homePage.addSingleProductToCart();
        Thread.sleep(1000);

        Assert.assertTrue(homePage.isToastSuccessDisplayed(), "Phải có thông báo toast thêm vào giỏ thành công!");
        int countAfter = homePage.getCartBadgeCount();
        System.out.println("+ Số lượng badge sau khi thêm: " + countAfter);

        Assert.assertEquals(countAfter, countBefore + 1, "Số lượng trên icon giỏ hàng phải tăng thêm 1!");
        System.out.println("=> PASSED: Test case 1 Shopee thành công!");
    }

    @Test(priority = 2, description = "Test case 2: Thêm sản phẩm có biến thể (Màu sắc, Size, Số lượng)")
    public void testAddVariationProductToCart() throws InterruptedException {
        System.out.println(">>> [BÀI 10 - SHOPEE TC2] Thêm sản phẩm có biến thể vào giỏ hàng...");

        ShopeeHomePage homePage = new ShopeeHomePage(driver);
        homePage.open(shopeeUrl);

        int countBefore = homePage.getCartBadgeCount();

        // Thêm Giày Thể Thao: Màu 'Đen', Size '41', Số lượng 2
        homePage.addProductWithVariations("Đen", "41", 2);
        Thread.sleep(1000);

        Assert.assertTrue(homePage.isToastSuccessDisplayed());
        int countAfter = homePage.getCartBadgeCount();
        System.out.println("+ Số lượng badge sau khi thêm biến thể: " + countAfter);

        Assert.assertEquals(countAfter, countBefore + 2, "Số lượng giỏ hàng phải tăng thêm 2!");
        System.out.println("=> PASSED: Test case 2 Shopee thành công!");
    }

    @Test(priority = 3, description = "Test case 3: Cập nhật số lượng và xóa sản phẩm trong giỏ hàng")
    public void testUpdateAndRemoveFromCart() throws InterruptedException {
        System.out.println(">>> [BÀI 10 - SHOPEE TC3] Quản lý giỏ hàng: Cập nhật số lượng & Xóa...");

        ShopeeHomePage homePage = new ShopeeHomePage(driver);
        ShopeeCartPage cartPage = new ShopeeCartPage(driver);

        homePage.open(shopeeUrl);
        homePage.addSingleProductToCart();
        Thread.sleep(1000);

        // Mở trang giỏ hàng
        homePage.goToCartPage();
        Thread.sleep(1000);

        int rows = cartPage.getCartItemRowsCount();
        System.out.println("+ Số dòng sản phẩm trong giỏ: " + rows);
        Assert.assertTrue(rows >= 1, "Giỏ hàng phải có ít nhất 1 sản phẩm");

        // Cập nhật số lượng sản phẩm đầu tiên lên 3
        cartPage.updateItemQuantity(0, 3);
        Thread.sleep(1000);

        // Xóa sản phẩm khỏi giỏ hàng
        cartPage.removeItem(0);
        Thread.sleep(1500);

        Assert.assertTrue(cartPage.isEmptyCartMessageDisplayed(), "Giỏ hàng phải hiển thị thông báo còn trống!");
        System.out.println("=> PASSED: Test case 3 Shopee thành công!");
    }

    public static void main(String[] args) {
        ShopeeCartTest test = new ShopeeCartTest();
        test.beforeSuite();
        test.setUp();
        try {
            test.testAddSingleProductToCart();
            test.testAddVariationProductToCart();
            test.testUpdateAndRemoveFromCart();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
            test.afterSuite();
        }
    }
}
