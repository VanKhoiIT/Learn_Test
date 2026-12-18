package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import pages.PimAddEmployeePage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 8 - TEST LAYER: PIM ADD EMPLOYEE TEST (ORANGEHRM)
 * ==============================================================================
 */
public class PimEmployeeTest extends BaseTest {

    private final String URL = "https://opensource-demo.orangehrmlive.com/";

    @Test(priority = 1, description = "Kiểm thử thêm mới hồ sơ nhân sự trong phân hệ PIM")
    public void testAddNewEmployee() throws InterruptedException {
        System.out.println(">>> [BÀI 8] Test Thêm nhân sự mới trong PIM...");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        PimAddEmployeePage pimPage = new PimAddEmployeePage(driver);

        // 1. Đăng nhập
        loginPage.open(URL);
        loginPage.login("Admin", "admin123");
        Thread.sleep(2000);

        // 2. Chuyển sang PIM
        dashboardPage.navigateToMenu("PIM");
        Thread.sleep(1500);

        // 3. Mở tab Add Employee
        pimPage.openAddEmployeeTab();
        Thread.sleep(1500);

        // 4. Nhập thông tin nhân viên mới
        long timestamp = System.currentTimeMillis() % 10000;
        String fName = "AutoTester";
        String mName = "Mid";
        String lName = "User" + timestamp;
        System.out.println("+ Đang tạo nhân viên: " + fName + " " + lName);

        pimPage.createEmployee(fName, mName, lName);
        Thread.sleep(3000);

        // 5. Xác nhận hồ sơ đã được tạo
        Assert.assertTrue(pimPage.isProfileCreatedSuccessfully(), 
                "Sau khi lưu phải mở trang Personal Details của nhân viên mới!");
        System.out.println("=> PASSED: Thêm mới nhân viên thành công qua POM và Maven!");
    }

    public static void main(String[] args) {
        PimEmployeeTest test = new PimEmployeeTest();
        test.setUp();
        try {
            test.testAddNewEmployee();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
