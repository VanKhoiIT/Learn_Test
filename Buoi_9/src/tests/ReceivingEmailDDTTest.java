package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.InboxPage;
import pages.WebmailLoginPage;
import utils.ConfigReader;
import utils.ExcelUtils;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 9 - TÍNH NĂNG 3: NHẬN VÀ ĐỌC THƯ (RECEIVING AN EMAIL)
 * Đề bài:
 * - Gmail.com được mở lên -> Login -> Kiểm tra email -> Đọc email -> Logout
 * - Lấy danh sách tài khoản người dùng từ file Excel (Sheet: Users)
 * ==============================================================================
 */
public class ReceivingEmailDDTTest extends BaseTest {

    @DataProvider(name = "usersDataProvider")
    public Object[][] getUsersData() {
        String excelPath = ConfigReader.getProperty("excel.path", "testdata/testdata.xlsx");
        return ExcelUtils.getSheetData(excelPath, "Users");
    }

    @Test(dataProvider = "usersDataProvider", priority = 3, description = "Nhận và đọc email với nhiều người dùng khác nhau")
    public void testReceivingAndReadingEmail(String username, String password, String role) throws InterruptedException {
        System.out.println(">>> [BÀI 9 - DDT NHẬN THƯ] Đang kiểm tra hộp thư cho User: " + username + " (Role: " + role + ")");

        WebmailLoginPage loginPage = new WebmailLoginPage(driver);
        InboxPage inboxPage = new InboxPage(driver);

        // 1. Mở trang Webmail
        loginPage.open(baseUrl);

        // 2. Login với user đọc từ Excel
        loginPage.login(username, password);
        Thread.sleep(1000);

        // 3. Mở Hộp thư đến (Inbox)
        inboxPage.openInboxTab();

        // 4. Kiểm tra và mở email đầu tiên
        inboxPage.clickFirstEmail();
        Thread.sleep(1500);

        // 5. Xác nhận nội dung chi tiết bức thư đã hiển thị
        Assert.assertTrue(inboxPage.isEmailDetailDisplayed(), "Khu vực chi tiết bức thư phải hiển thị");
        String subject = inboxPage.getDetailSubject();
        String content = inboxPage.getDetailContent();
        System.out.println("=> [Email Đã đọc] Subject: " + subject + " | Nội dung: " + content);

        Assert.assertFalse(subject.isEmpty(), "Chủ đề thư không được rỗng");
        Assert.assertFalse(content.isEmpty(), "Nội dung thư không được rỗng");

        // 6. Logout
        loginPage.logout();
        System.out.println("=> PASSED: Đọc email thành công cho tài khoản " + username);
    }

    public static void main(String[] args) {
        ReceivingEmailDDTTest test = new ReceivingEmailDDTTest();
        test.beforeSuite();
        test.setUp();
        try {
            test.testReceivingAndReadingEmail("tester3@gmail.com", "Pass789!@#", "Viewer");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
            test.afterSuite();
        }
    }
}
