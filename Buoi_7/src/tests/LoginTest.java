package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 7 - TEST LAYER: LOGIN TEST VỚI MÔ HÌNH POM
 * Đã thêm các khoảng dừng (Thread.sleep) để người kiểm thử quan sát rõ ràng từng bước
 * ==============================================================================
 */
public class LoginTest extends BaseTest {

    private final String URL = "https://opensource-demo.orangehrmlive.com/";

    /**
     * Test case 1: Đăng nhập thành công và Đăng xuất (kịch bản Happy Path)
     */
    @Test(priority = 1, description = "Kiểm thử đăng nhập thành công với POM")
    public void testLoginSuccessPOM() throws InterruptedException {
        System.out.println(">>> [BÀI 7 - POM] Test 1: Đăng nhập thành công và Đăng xuất...");
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        // 1. Mở trang đăng nhập
        loginPage.open(URL);
        System.out.println("+ Đã mở trang đăng nhập: " + URL);
        Thread.sleep(2500); // Dừng 2.5s để quan sát form đăng nhập vừa tải

        // 2. Nhập Username
        loginPage.enterUsername("Admin");
        System.out.println("+ Đã nhập Username: Admin");
        Thread.sleep(1500); // Dừng 1.5s để quan sát chữ Admin trong ô nhập

        // 3. Nhập Password
        loginPage.enterPassword("admin123");
        System.out.println("+ Đã nhập Password: ••••••••");
        Thread.sleep(1500); // Dừng 1.5s để quan sát mật khẩu đã điền

        // 4. Click nút Login
        loginPage.clickLogin();
        System.out.println("+ Đã click nút Login");
        Thread.sleep(3000); // Dừng 3s để người dùng chiêm ngưỡng trang Dashboard quản trị

        // 5. Khẳng định kết quả tại trang Dashboard
        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"), "URL phải chứa '/dashboard'");
        Assert.assertTrue(dashboardPage.isUserDropdownDisplayed(), "Dropdown người dùng phải hiển thị");
        System.out.println("=> PASSED: Đăng nhập thành công vào trang Dashboard qua mô hình POM!");
        Thread.sleep(2000); // Dừng 2s trước khi tiến hành đăng xuất

        // 6. Thực hiện Logout để hoàn tất chu trình kiểm thử
        System.out.println("+ Bắt đầu quy trình Đăng xuất (Logout)...");
        dashboardPage.logout();
        Thread.sleep(2500); // Dừng 2.5s để quan sát trang đăng xuất và quay về form Login

        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Sau khi logout phải thấy nút Login");
        System.out.println("=> PASSED: Đăng xuất thành công, đã quay về trang Login!");
        Thread.sleep(2500); // Dừng 2.5s trước khi kết thúc ca kiểm thử 1
    }

    /**
     * Test case 2: Đăng nhập thất bại khi nhập sai mật khẩu (kịch bản Negative)
     */
    @Test(priority = 2, description = "Kiểm thử đăng nhập thất bại với sai mật khẩu")
    public void testLoginInvalidPasswordPOM() throws InterruptedException {
        System.out.println(">>> [BÀI 7 - POM] Test 2: Đăng nhập với mật khẩu sai...");
        LoginPage loginPage = new LoginPage(driver);

        // 1. Mở trang đăng nhập
        loginPage.open(URL);
        System.out.println("+ Đã mở trang đăng nhập");
        Thread.sleep(2500); // Dừng 2.5s quan sát form đăng nhập

        // 2. Nhập Username hợp lệ
        loginPage.enterUsername("Admin");
        System.out.println("+ Đã nhập Username: Admin");
        Thread.sleep(1500); // Dừng 1.5s để quan sát

        // 3. Nhập Password sai
        loginPage.enterPassword("sai_mat_khau_123");
        System.out.println("+ Đã nhập Password sai: sai_mat_khau_123");
        Thread.sleep(1500); // Dừng 1.5s để quan sát

        // 4. Click Login
        loginPage.clickLogin();
        System.out.println("+ Đã click nút Login");
        Thread.sleep(2500); // Dừng 2.5s để quan sát hộp thông báo lỗi màu đỏ xuất hiện

        // 5. Kiểm tra thông báo lỗi
        String error = loginPage.getErrorMessage();
        System.out.println("=> Thông báo lỗi hiển thị trên trang: " + error);
        Assert.assertEquals(error, "Invalid credentials", "Thông báo lỗi phải là 'Invalid credentials'");
        System.out.println("=> PASSED: Xác thực thông báo lỗi đăng nhập thành công!");

        Thread.sleep(3000); // Dừng 3s để người kiểm thử đọc rõ thông báo lỗi trước khi đóng trình duyệt
    }
}
