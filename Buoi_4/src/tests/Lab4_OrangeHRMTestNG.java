package tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 4 - LAB 4
 * Yêu cầu đề bài:
 * - Sử dụng annotation @Test của TestNG để test tiêu đề website:
 *   https://opensource-demo.orangehrmlive.com/
 * - Sử dụng các hàm khẳng định Assert của TestNG (assertEquals, assertTrue)
 * ==============================================================================
 */
public class Lab4_OrangeHRMTestNG extends BaseTest {

    private final String EXPECTED_TITLE = "OrangeHRM";
    private final String TARGET_URL = "https://opensource-demo.orangehrmlive.com/";

    /**
     * Test case 1: Kiểm thử tiêu đề trang đăng nhập bằng TestNG
     */
    @Test(priority = 1, description = "Kiểm tra tiêu đề website OrangeHRM bằng TestNG Assert")
    public void testOrangeHRMTitle() {
        System.out.println(">>> [BÀI 4 - LAB 4] Test 1: Kiểm tra tiêu đề website...");
        driver.get(TARGET_URL);

        String actualTitle = driver.getTitle();
        System.out.println("+ Actual Title  : " + actualTitle);
        System.out.println("+ Expected Title: " + EXPECTED_TITLE);

        // Khẳng định tiêu đề bằng TestNG Assert.assertEquals
        Assert.assertEquals(actualTitle, EXPECTED_TITLE, "Tiêu đề website không khớp với mong đợi!");
        System.out.println("=> PASSED: Tiêu đề website khớp 100% với mong đợi!");
    }

    /**
     * Test case 2: Kiểm thử địa chỉ URL hợp lệ
     */
    @Test(priority = 2, description = "Kiểm tra URL website có chứa tên miền chính xác")
    public void testOrangeHRMUrl() {
        System.out.println(">>> [BÀI 4 - LAB 4] Test 2: Kiểm tra URL...");
        driver.get(TARGET_URL);

        String currentUrl = driver.getCurrentUrl();
        System.out.println("+ Current URL: " + currentUrl);

        // Khẳng định URL chứa domain mong đợi
        Assert.assertTrue(currentUrl.contains("orangehrmlive.com"), "URL phải chứa domain orangehrmlive.com");
        System.out.println("=> PASSED: URL hợp lệ!");
    }

    /**
     * Test case 3: Kiểm thử đăng nhập và kiểm tra tiêu đề trang Dashboard
     */
    @Test(priority = 3, description = "Kiểm thử đăng nhập và xác thực Dashboard bằng TestNG")
    public void testOrangeHRMLoginAndDashboardTitle() {
        System.out.println(">>> [BÀI 4 - LAB 4] Test 3: Đăng nhập và xác thực Dashboard...");
        driver.get(TARGET_URL);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        userField.sendKeys("Admin");

        WebElement passField = driver.findElement(By.name("password"));
        passField.sendKeys("admin123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Chờ điều hướng vào Dashboard
        wait.until(ExpectedConditions.urlContains("/dashboard"));

        String dashboardTitle = driver.getTitle();
        System.out.println("+ Dashboard Title: " + dashboardTitle);
        Assert.assertEquals(dashboardTitle, EXPECTED_TITLE, "Tiêu đề trang Dashboard phải là OrangeHRM");
        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"), "URL phải chứa '/dashboard'");

        System.out.println("=> PASSED: Đăng nhập và xác thực Dashboard thành công!");
    }

    // Cho phép chạy độc lập trong Eclipse
    public static void main(String[] args) {
        Lab4_OrangeHRMTestNG runner = new Lab4_OrangeHRMTestNG();
        runner.setUp();
        try {
            runner.testOrangeHRMTitle();
            runner.testOrangeHRMUrl();
            runner.testOrangeHRMLoginAndDashboardTitle();
        } finally {
            runner.tearDown();
        }
    }
}
