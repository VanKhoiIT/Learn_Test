package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.orangehrm.OrangeHrmLoginPage;
import pages.orangehrm.OrangeHrmPimPage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 10 - TÍNH NĂNG 3: ORANGEHRM END-TO-END PIM LIFECYCLE
 * Đề bài:
 * - https://opensource-demo.orangehrmlive.com/
 * - Quy trình E2E Quản lý nhân sự PIM:
 *   1. Đăng nhập Admin
 *   2. Tạo nhân viên mới trong PIM
 *   3. Xác nhận hồ sơ cá nhân
 *   4. Tìm kiếm nhân viên vừa tạo
 *   5. Xóa nhân viên dọn dẹp dữ liệu
 * ==============================================================================
 */
public class OrangeHrmE2ETest extends BaseTest {

    private final String ORANGEHRM_URL = "https://opensource-demo.orangehrmlive.com/";

    @Test(priority = 1, description = "Kiểm thử vòng đời nhân viên End-to-End trên OrangeHRM")
    public void testOrangeHrmPimEmployeeLifecycle() throws InterruptedException {
        System.out.println(">>> [BÀI 10 - ORANGEHRM E2E] Bắt đầu kiểm thử chu trình nhân sự PIM...");

        OrangeHrmLoginPage loginPage = new OrangeHrmLoginPage(driver);
        OrangeHrmPimPage pimPage = new OrangeHrmPimPage(driver);

        // 1. Đăng nhập
        loginPage.open(ORANGEHRM_URL);
        loginPage.login("Admin", "admin123");
        Thread.sleep(2000);

        // 2. Chuyển sang PIM
        pimPage.navigateToPim();
        Thread.sleep(1500);

        // 3. Thêm mới nhân viên
        pimPage.openAddEmployee();
        Thread.sleep(1500);

        long idSuffix = System.currentTimeMillis() % 10000;
        String fName = "TesterE2E";
        String lName = "User" + idSuffix;
        System.out.println("+ Đang tạo nhân viên mới: " + fName + " " + lName);

        pimPage.createNewEmployee(fName, lName);
        Thread.sleep(3000);

        Assert.assertTrue(pimPage.isPersonalDetailsDisplayed(), "Hồ sơ Personal Details phải hiển thị sau khi lưu!");
        System.out.println("+ Đã lưu hồ sơ nhân viên thành công.");

        // 4. Tìm kiếm nhân viên vừa tạo trong Employee List
        pimPage.navigateToPim();
        Thread.sleep(1500);
        System.out.println("+ Tìm kiếm nhân viên theo tên: " + fName);
        pimPage.searchEmployeeByName(fName);
        Thread.sleep(2000);

        Assert.assertTrue(pimPage.hasSearchResults(), "Phải tìm thấy nhân viên trong danh sách kết quả!");
        System.out.println("+ Tìm kiếm thành công nhân viên trong hệ thống.");

        // 5. Xóa nhân viên vừa tạo
        pimPage.deleteFirstEmployeeInResults();
        Thread.sleep(2000);
        System.out.println("+ Đã xóa nhân viên kiểm thử.");

        System.out.println("=> PASSED: Hoàn thành kịch bản End-to-End PIM trên OrangeHRM!");
    }

    public static void main(String[] args) {
        OrangeHrmE2ETest test = new OrangeHrmE2ETest();
        test.setUp();
        try {
            test.testOrangeHrmPimEmployeeLifecycle();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
