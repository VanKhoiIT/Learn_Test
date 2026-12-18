package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPageFactory;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 7 - PHẦN MỞ RỘNG: KIỂM THỬ VỚI PAGE FACTORY
 * ==============================================================================
 */
public class PageFactoryTest extends BaseTest {

    @Test(priority = 1, description = "Kiểm thử đăng nhập bằng mô hình Page Factory (@FindBy)")
    public void testPageFactoryLogin() throws InterruptedException {
        System.out.println(">>> [BÀI 7 - PHẦN MỞ RỘNG] Kiểm thử Page Factory (@FindBy)...");

        LoginPageFactory pageFactory = new LoginPageFactory(driver);
        pageFactory.open("https://opensource-demo.orangehrmlive.com/");

        Assert.assertTrue(pageFactory.isLoginButtonPresent(), "Nút login phải hiển thị qua @FindBy");

        pageFactory.loginWithPageFactory("Admin", "admin123");
        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"), "Đăng nhập Page Factory thành công!");
        System.out.println("=> PASSED: Kiểm thử Page Factory thành công 100%!");
    }

    public static void main(String[] args) {
        PageFactoryTest test = new PageFactoryTest();
        test.setUp();
        try {
            test.testPageFactoryLogin();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
