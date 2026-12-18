package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.ContactsPage;
import pages.WebmailLoginPage;
import utils.ConfigReader;
import utils.ExcelUtils;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 9 - TÍNH NĂNG 2: TẠO LIÊN HỆ / CONTACTS (DATA-DRIVEN TỪ EXCEL)
 * Đề bài:
 * - Gmail.com được mở lên -> Login -> Chọn contacts -> Tạo contact -> Save -> Logout
 * - Lấy dữ liệu tham số từ file Excel testdata.xlsx (Sheet: Contacts)
 * - Tự động ghi kết quả kiểm thử (Passed / Failed) ngược lại vào file Excel!
 * ==============================================================================
 */
public class CreateContactsDDTTest extends BaseTest {

    private static int rowIndex = 1;

    @DataProvider(name = "contactsDataProvider")
    public Object[][] getContactsData() {
        String excelPath = ConfigReader.getProperty("excel.path", "testdata/testdata.xlsx");
        return ExcelUtils.getSheetData(excelPath, "Contacts");
    }

    @Test(dataProvider = "contactsDataProvider", priority = 2, description = "Tạo contact mới tham số hóa từ Excel")
    public void testCreateContactsWithDDT(String name, String email, String phone, String currentStatus) throws InterruptedException {
        System.out.println(">>> [BÀI 9 - DDT TẠO CONTACT] Đang tạo contact: " + name + " | Email: " + email);

        WebmailLoginPage loginPage = new WebmailLoginPage(driver);
        ContactsPage contactsPage = new ContactsPage(driver);
        String excelPath = ConfigReader.getProperty("excel.path", "testdata/testdata.xlsx");

        try {
            // 1. Mở trang Webmail
            loginPage.open(baseUrl);

            // 2. Login
            loginPage.login("tester2@gmail.com", "Pass456!@#");
            Thread.sleep(1000);

            // 3. Mở tab Contacts
            contactsPage.openContactsTab();

            // 4. Tạo contact mới
            contactsPage.createContact(name, email, phone);
            Thread.sleep(1500);

            // 5. Xác nhận contact đã hiển thị trong bảng
            Assert.assertTrue(contactsPage.isContactCreatedInTable(name), "Tên contact phải xuất hiện trong bảng!");
            System.out.println("+ Đã lưu và xác nhận contact: " + name);

            // 6. Logout
            loginPage.logout();

            // Ghi kết quả Passed vào cột 3 (Status) trong Excel
            ExcelUtils.setCellData(excelPath, "Contacts", rowIndex++, 3, "Passed");
            System.out.println("=> Ghi nhận thành công 'Passed' vào Excel cho dòng " + (rowIndex - 1));

        } catch (Exception e) {
            ExcelUtils.setCellData(excelPath, "Contacts", rowIndex++, 3, "Failed");
            Assert.fail("Kiểm thử tạo contact thất bại: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        CreateContactsDDTTest test = new CreateContactsDDTTest();
        test.beforeSuite();
        test.setUp();
        try {
            test.testCreateContactsWithDDT("Test Person", "person@test.com", "0123456789", "Pending");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
            test.afterSuite();
        }
    }
}
