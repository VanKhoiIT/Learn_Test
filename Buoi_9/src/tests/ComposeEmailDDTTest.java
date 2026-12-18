package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.ComposeEmailPage;
import pages.WebmailLoginPage;
import utils.ConfigReader;
import utils.ExcelUtils;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 9 - TÍNH NĂNG 1: SOẠN VÀ GỬI THƯ (DATA-DRIVEN TỪ EXCEL)
 * Đề bài:
 * - Gmail.com được mở lên -> Login -> Soạn email -> Viết nội dung, thêm tệp đính kèm -> Send email -> Logout
 * - Lấy dữ liệu tham số từ file Excel testdata.xlsx (Sheet: ComposeEmails)
 * - Tự động ghi kết quả kiểm thử (Passed / Failed) ngược lại vào file Excel!
 * ==============================================================================
 */
public class ComposeEmailDDTTest extends BaseTest {

    private static int rowIndex = 1;

    @DataProvider(name = "composeEmailDataProvider")
    public Object[][] getComposeData() {
        String excelPath = ConfigReader.getProperty("excel.path", "testdata/testdata.xlsx");
        return ExcelUtils.getSheetData(excelPath, "ComposeEmails");
    }

    @Test(dataProvider = "composeEmailDataProvider", priority = 1, description = "Soạn và gửi email tham số hóa từ Excel")
    public void testComposeEmailWithDDT(String recipient, String subject, String body, String attachment, String currentStatus) throws InterruptedException {
        System.out.println(">>> [BÀI 9 - DDT SOẠN THƯ] Đang kiểm thử với Recipient: " + recipient + " | Subject: " + subject);

        WebmailLoginPage loginPage = new WebmailLoginPage(driver);
        ComposeEmailPage composePage = new ComposeEmailPage(driver);

        String excelPath = ConfigReader.getProperty("excel.path", "testdata/testdata.xlsx");

        try {
            // 1. Mở trang Webmail AUT
            loginPage.open(baseUrl);

            // 2. Login
            loginPage.login("tester1@gmail.com", "Pass123!@#");
            Thread.sleep(1000);

            // 3. Mở tab Soạn thư
            composePage.openComposeTab();

            // 4. Nhập nội dung và đính kèm file
            String attachPath = "testdata/" + attachment;
            composePage.composeEmail(recipient, subject, body, attachPath);
            Thread.sleep(1500);

            // 5. Xác nhận gửi thành công
            Assert.assertTrue(composePage.isSendSuccessToastDisplayed(), "Phải xuất hiện thông báo gửi thư thành công!");
            System.out.println("+ Gửi email thành công tới: " + recipient);

            // 6. Logout
            loginPage.logout();

            // Ghi kết quả Passed vào cột 4 (Status) trong file Excel
            ExcelUtils.setCellData(excelPath, "ComposeEmails", rowIndex++, 4, "Passed");
            System.out.println("=> Ghi nhận thành công 'Passed' vào Excel cho dòng " + (rowIndex - 1));

        } catch (Exception e) {
            ExcelUtils.setCellData(excelPath, "ComposeEmails", rowIndex++, 4, "Failed");
            Assert.fail("Kiểm thử soạn thư thất bại: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ComposeEmailDDTTest test = new ComposeEmailDDTTest();
        test.beforeSuite();
        test.setUp();
        try {
            test.testComposeEmailWithDDT("client@test.com", "Subject Test", "Body Test", "test_attachment.txt", "Pending");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
            test.afterSuite();
        }
    }
}
