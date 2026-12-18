package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.PimPage;
import utils.ConfigReader;

/**
 * ==============================================================================
 * CÂU I.2: KIỂM THỬ TRANG PIM CỦA ORANGEHRM TRONG 01 TEST CASE
 * a) Chức năng + Add trong mục Employee List
 * b) Chức năng Search trong mục Employee List
 * ==============================================================================
 */
public class PimEmployeeTest extends BaseTest {

    @Test(priority = 1, description = "Câu I.2: Kiểm thử + Add và Search trong mục Employee List của PIM (01 test case)")
    public void testAddAndSearchEmployeeInPim() throws InterruptedException {
        System.out.println(">>> [CÂU I.2 - PIM] Bắt đầu kiểm thử + Add và Search trong Employee List...");

        LoginPage loginPage = new LoginPage(driver);
        PimPage pimPage = new PimPage(driver);

        String adminUser = ConfigReader.getProperty("admin.username", "Admin");
        String adminPass = ConfigReader.getProperty("admin.password", "admin123");

        // 1. Mở trang web và đăng nhập Admin
        loginPage.open(baseUrl);
        loginPage.login(adminUser, adminPass);
        Assert.assertTrue(loginPage.isLoggedIn(), "Phải đăng nhập thành công trước khi vào PIM!");
        Thread.sleep(1500);

        // 2. Điều hướng vào trang PIM (mặc định mở sẵn Employee List)
        pimPage.openPimMenu();
        Thread.sleep(1500);

        // 3. [Câu I.2a] Test chức năng + Add trong mục Employee List
        pimPage.clickAddButton();
        Thread.sleep(1500);

        long suffix = System.currentTimeMillis() % 10000;
        String firstName = "AutoTest";
        String middleName = "Van";
        String lastName = "User" + suffix;

        String createdEmployeeId = pimPage.fillAndSaveNewEmployee(firstName, middleName, lastName);
        System.out.println("+ [2a - Add] Đã thêm nhân viên: " + firstName + " " + middleName + " " + lastName
                + " | Employee Id: " + createdEmployeeId);
        Thread.sleep(2500);

        Assert.assertTrue(pimPage.isPersonalDetailsDisplayed(),
                "Sau khi bấm Save phải chuyển sang trang Personal Details của nhân viên vừa tạo!");
        System.out.println("=> PASSED [2a]: Thêm mới nhân viên qua nút + Add thành công!");

        // 4. [Câu I.2b] Test chức năng Search trong mục Employee List
        pimPage.openEmployeeList();
        Thread.sleep(1500);

        pimPage.searchEmployee(firstName + " " + lastName, createdEmployeeId);
        System.out.println("+ [2b - Search] Đã tìm kiếm nhân viên với Employee Id: " + createdEmployeeId);
        Thread.sleep(2000);

        int resultCount = pimPage.getSearchResultCount();
        String firstRowText = pimPage.getFirstResultRowText();
        System.out.println("----------------------------------------------------------");
        System.out.println("=> Số bản ghi tìm thấy: " + resultCount);
        System.out.println("=> Nội dung dòng đầu tiên: " + firstRowText.replace("\n", " | "));
        System.out.println("----------------------------------------------------------");

        Assert.assertTrue(resultCount >= 1, "Phải tìm thấy ít nhất 1 nhân viên vừa tạo!");
        Assert.assertTrue(firstRowText.contains(createdEmployeeId) || firstRowText.contains(lastName),
                "Kết quả tìm kiếm phải chứa đúng thông tin nhân viên vừa thêm!");

        System.out.println("=> PASSED [2b]: Chức năng Search trong Employee List hoạt động chính xác!");
    }
}

