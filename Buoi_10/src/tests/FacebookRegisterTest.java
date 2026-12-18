package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.facebook.FacebookRegisterPage;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 10 - TÍNH NĂNG 2: FACEBOOK (TẠO TÀI KHOẢN MỚI / XÁC NHẬN)
 * Đề bài:
 * - Mở facebook.com
 * - Bấm nút "Tạo tài khoản mới"
 * - Điền đầy đủ thông tin vào form đăng ký (Họ, Tên, Email, Mật khẩu, Ngày sinh, Giới tính)
 * - Xác nhận biểu mẫu hoạt động chuẩn xác
 * ==============================================================================
 */
public class FacebookRegisterTest extends BaseTest {

    @Test(priority = 1, description = "Kiểm thử điền form Tạo tài khoản mới trên Facebook")
    public void testFacebookNewAccountRegistration() throws InterruptedException {
        System.out.println(">>> [BÀI 10 - FACEBOOK ĐĂNG KÝ] Bắt đầu kiểm thử form tạo tài khoản...");

        FacebookRegisterPage fbPage = new FacebookRegisterPage(driver);

        // 1. Mở trang chủ Facebook
        fbPage.openFacebook();
        Thread.sleep(1500);

        // 2. Click nút "Tạo tài khoản mới"
        fbPage.clickCreateNewAccount();
        Thread.sleep(2000);

        // 3. Xác nhận form đăng ký đã hiển thị
        Assert.assertTrue(fbPage.isRegistrationFormDisplayed(), "Popup form đăng ký phải hiển thị!");

        // 4. Nhập đầy đủ thông tin đăng ký
        String firstName = "Van";
        String lastName = "Nguyen";
        String email = "auto.tester.2026@testmail.com";
        String password = "SecurePass@2026";
        String day = "15";
        String month = "6";
        String year = "1998";
        String gender = "Nam";

        fbPage.fillRegistrationForm(firstName, lastName, email, password, day, month, year, gender);
        Thread.sleep(2000);

        System.out.println("+ Đã điền đầy đủ form đăng ký:");
        System.out.println("  - Họ tên: " + lastName + " " + firstName);
        System.out.println("  - Email : " + email);
        System.out.println("  - Ngày sinh: " + day + "/" + month + "/" + year);
        System.out.println("  - Giới tính: " + gender);

        // 5. Submit biểu mẫu đăng ký
        fbPage.submitRegistration();
        Thread.sleep(2000);

        System.out.println("=> PASSED: Kiểm thử Tạo tài khoản mới Facebook hoàn thành!");
    }

    public static void main(String[] args) {
        FacebookRegisterTest test = new FacebookRegisterTest();
        test.setUp();
        try {
            test.testFacebookNewAccountRegistration();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
