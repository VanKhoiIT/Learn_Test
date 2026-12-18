package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.AdminUserManagementPage;
import pages.DashboardPage;
import pages.LoginPage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 8 - TEST LAYER: ADMIN USER MANAGEMENT TEST (ORANGEHRM)
 * ==============================================================================
 */
public class AdminUserManagementTest extends BaseTest {

    private final String URL = "https://opensource-demo.orangehrmlive.com/";

    @Test(priority = 1, description = "Kiểm thử tìm kiếm tài khoản người dùng trong phân hệ Admin")
    public void testSearchAdminUser() throws InterruptedException {
        System.out.println(">>> [BÀI 8] Test Tìm kiếm người dùng Admin...");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        AdminUserManagementPage adminPage = new AdminUserManagementPage(driver);

        // 1. Đăng nhập
        loginPage.open(URL);
        loginPage.login("Admin", "admin123");
        Thread.sleep(2000);

        // 2. Điều hướng vào menu Admin
        dashboardPage.navigateToMenu("Admin");
        Thread.sleep(1500);

        // 3. Tìm kiếm username "Admin"
        System.out.println("+ [Admin] Đang tìm kiếm tài khoản 'Admin'...");
        adminPage.searchUser("Admin");
        Thread.sleep(2000);

        // 4. Khẳng định có kết quả trả về trong bảng
        int count = adminPage.getResultsCount();
        System.out.println("=> Số lượng kết quả tìm thấy: " + count);
        Assert.assertTrue(count >= 1, "Bảng kết quả phải trả về ít nhất 1 dòng!");

        String firstUsername = adminPage.getFirstRowUsername();
        System.out.println("=> Username dòng đầu tiên: " + firstUsername);
        Assert.assertEquals(firstUsername, "Admin", "Username tìm thấy phải là 'Admin'");

        System.out.println("=> PASSED: Chức năng tìm kiếm người dùng trong Admin hoạt động chính xác!");
    }

    public static void main(String[] args) {
        AdminUserManagementTest test = new AdminUserManagementTest();
        test.setUp();
        try {
            test.testSearchAdminUser();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
