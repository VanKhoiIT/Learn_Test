package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.TextBoxPage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 7 - TEST LAYER: DEMOQA TEXT BOX VỚI POM
 * ==============================================================================
 */
public class DemoQATextBoxPOMTest extends BaseTest {

    @Test(priority = 1, description = "Kiểm thử điền form và xác nhận kết quả DemoQA qua POM")
    public void testTextBoxFormPOM() throws InterruptedException {
        System.out.println(">>> [BÀI 7 - POM] Test Form DemoQA Text Box qua POM...");

        TextBoxPage textBoxPage = new TextBoxPage(driver);

        String testName = "Tran Thi B";
        String testEmail = "tranthib@example.com";
        String testCurrentAddr = "789 Đường Hùng Vương, TP. Quy Nhơn";
        String testPermAddr = "012 Đường An Dương Vương, TP. Quy Nhơn";

        // 1. Mở trang Text Box
        textBoxPage.open();

        // 2. Điền form qua phương thức nghiệp vụ của Page Object
        textBoxPage.fillForm(testName, testEmail, testCurrentAddr, testPermAddr);
        Thread.sleep(1000);

        // 3. Submit
        textBoxPage.clickSubmit();
        Thread.sleep(1500);

        // 4. Khẳng định dữ liệu xuất ra
        String actualName = textBoxPage.getOutputName();
        String actualEmail = textBoxPage.getOutputEmail();
        String actualCurAddr = textBoxPage.getOutputCurrentAddress();
        String actualPermAddr = textBoxPage.getOutputPermanentAddress();

        System.out.println("----------------------------------------------------------");
        System.out.println("=> Output Name        : " + actualName);
        System.out.println("=> Output Email       : " + actualEmail);
        System.out.println("=> Output Current Addr: " + actualCurAddr);
        System.out.println("=> Output Perm Addr   : " + actualPermAddr);
        System.out.println("----------------------------------------------------------");

        Assert.assertTrue(actualName.contains(testName), "Tên output phải chứa: " + testName);
        Assert.assertTrue(actualEmail.contains(testEmail), "Email output phải chứa: " + testEmail);
        Assert.assertTrue(actualCurAddr.contains(testCurrentAddr), "Current Address phải khớp");
        Assert.assertTrue(actualPermAddr.contains(testPermAddr), "Permanent Address phải khớp");

        System.out.println("=> PASSED: Kiểm thử DemoQA Text Box theo mô hình POM thành công!");
    }

    // Cho phép chạy độc lập trong Eclipse
    public static void main(String[] args) {
        DemoQATextBoxPOMTest test = new DemoQATextBoxPOMTest();
        test.setUp();
        try {
            test.testTextBoxFormPOM();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
