package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 8 - TEST LAYER: LOGIN FEATURES TEST (ORANGEHRM)
 * ==============================================================================
 */
public class LoginFeaturesTest extends BaseTest {

    private final String URL = "https://opensource-demo.orangehrmlive.com/";

    @Test(priority = 1, description = "Kiểm thử đăng nhập thành công với thông tin hợp lệ")
    public void testValidLogin() throws InterruptedException {
        System.out.println(">>> [BÀI 8] Test Đăng nhập thành công...");
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.open(URL);
        loginPage.login("Admin", "admin123");
        Thread.sleep(2000);

        Assert.assertTrue(dashboardPage.isDashboardLoaded(), "Dashboard phải được tải!");
        Assert.assertEquals(dashboardPage.getHeaderTitle(), "Dashboard", "Tiêu đề trang phải là 'Dashboard'");
        System.out.println("=> PASSED: Đăng nhập thành công!");

        dashboardPage.logout();
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Đã quay về trang Login sau logout");
    }

    @Test(priority = 2, description = "Kiểm thử đăng nhập thất bại khi sai mật khẩu")
    public void testInvalidPassword() {
        System.out.println(">>> [BÀI 8] Test Đăng nhập sai mật khẩu...");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open(URL);
        loginPage.login("Admin", "wrongpassword999");

        String errorText = loginPage.getInvalidCredentialsText();
        System.out.println("=> Thông báo lỗi: " + errorText);
        Assert.assertEquals(errorText, "Invalid credentials");
        System.out.println("=> PASSED: Đã bắt đúng thông báo lỗi sai thông tin đăng nhập!");
    }

    @Test(priority = 3, description = "Kiểm thử thông báo khi để trống trường thông tin đăng nhập")
    public void testEmptyCredentialsValidation() {
        System.out.println(">>> [BÀI 8] Test Bỏ trống username và password...");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open(URL);
        loginPage.login("", "");

        String userAlert = loginPage.getUsernameRequiredText();
        String passAlert = loginPage.getPasswordRequiredText();
        System.out.println("=> Username alert: " + userAlert + " | Password alert: " + passAlert);

        Assert.assertEquals(userAlert, "Required", "Cảnh báo username phải là 'Required'");
        Assert.assertEquals(passAlert, "Required", "Cảnh báo password phải là 'Required'");
        System.out.println("=> PASSED: Cảnh báo bắt buộc nhập thông tin hoạt động chính xác!");
    }

    // Cho phép chạy độc lập trong Eclipse
    public static void main(String[] args) {
        LoginFeaturesTest test = new LoginFeaturesTest();
        test.setUp();
        try {
            test.testValidLogin();
            test.testInvalidPassword();
            test.testEmptyCredentialsValidation();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
