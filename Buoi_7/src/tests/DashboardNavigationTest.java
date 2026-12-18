package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import pages.MaintenancePage;
import pages.MyInfoPage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 7 - TEST LAYER: DASHBOARD & NAVIGATION TEST VỚI POM
 * ==============================================================================
 */
public class DashboardNavigationTest extends BaseTest {

    private final String URL = "https://opensource-demo.orangehrmlive.com/";

    @Test(priority = 1, description = "Kiểm thử điều hướng Maintenance và My Info qua POM")
    public void testNavigationAndMyInfoPOM() throws InterruptedException {
        System.out.println(">>> [BÀI 7 - POM] Test Điều hướng Maintenance và My Info...");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        MaintenancePage maintenancePage = new MaintenancePage(driver);
        MyInfoPage myInfoPage = new MyInfoPage(driver);

        // 1. Đăng nhập
        loginPage.open(URL);
        loginPage.login("Admin", "admin123");
        Thread.sleep(2000);

        // 2. Điều hướng vào Maintenance
        dashboardPage.clickMaintenance();
        maintenancePage.confirmPassword("admin123");
        System.out.println("+ Đã hoàn tất bước vào menu Maintenance qua POM.");
        Thread.sleep(1500);

        // 3. Điều hướng vào My Info
        dashboardPage.clickMyInfo();
        Thread.sleep(2000);

        String fullName = myInfoPage.getEmployeeFullName();
        String employeeId = myInfoPage.getEmployeeId();

        System.out.println("----------------------------------------------------------");
        System.out.println("=> [POM] Employee Full Name: " + fullName);
        System.out.println("=> [POM] Employee ID       : " + employeeId);
        System.out.println("----------------------------------------------------------");

        Assert.assertFalse(fullName.isEmpty(), "Tên nhân viên không được rỗng");
        System.out.println("=> PASSED: Đọc thông tin cá nhân qua Page Object thành công!");
    }

    // Cho phép chạy độc lập trong Eclipse
    public static void main(String[] args) {
        DashboardNavigationTest test = new DashboardNavigationTest();
        test.setUp();
        try {
            test.testNavigationAndMyInfoPOM();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
