package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import pages.MyInfoPage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 8 - TEST LAYER: MY INFO UPDATE TEST (ORANGEHRM)
 * ==============================================================================
 */
public class MyInfoUpdateTest extends BaseTest {

    private final String URL = "https://opensource-demo.orangehrmlive.com/";

    @Test(priority = 1, description = "Kiểm thử xem và cập nhật thông tin My Info")
    public void testViewAndUpdateMyInfo() throws InterruptedException {
        System.out.println(">>> [BÀI 8] Test Xem và Cập nhật My Info...");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        MyInfoPage myInfoPage = new MyInfoPage(driver);

        // 1. Đăng nhập
        loginPage.open(URL);
        loginPage.login("Admin", "admin123");
        Thread.sleep(2000);

        // 2. Chuyển sang My Info
        dashboardPage.navigateToMenu("My Info");
        Thread.sleep(2000);

        // 3. Đọc thông tin cá nhân
        String fullName = myInfoPage.getFullName();
        String employeeId = myInfoPage.getEmployeeId();
        System.out.println("=> Full Name   : " + fullName);
        System.out.println("=> Employee ID : " + employeeId);
        Assert.assertFalse(fullName.isEmpty(), "Tên không được rỗng");

        // 4. Cập nhật Other Id và lưu
        String newOtherId = "ID-" + System.currentTimeMillis() % 100000;
        System.out.println("+ Cập nhật Other Id mới: " + newOtherId);
        myInfoPage.updateOtherId(newOtherId);
        Thread.sleep(2000);

        System.out.println("=> PASSED: Đã lưu thông tin cá nhân thành công!");
    }

    public static void main(String[] args) {
        MyInfoUpdateTest test = new MyInfoUpdateTest();
        test.setUp();
        try {
            test.testViewAndUpdateMyInfo();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
