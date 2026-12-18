package tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 3 - LAB 4.2
 * Yêu cầu đề bài:
 * - Tạo kịch bản test đối với chức năng Đăng nhập của facebook.com
 * - Nhập email, password, bấm đăng nhập
 * ==============================================================================
 */
public class Lab4_FacebookLogin {

    public static void main(String[] args) throws InterruptedException {
        System.out.println(">>> [BÀI 3 - LAB 4.2] Bắt đầu kiểm thử chức năng Đăng nhập Facebook...");

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. Mở trang Facebook
        driver.get("https://www.facebook.com/");
        Thread.sleep(1500);

        // 2. Nhập Email hoặc số điện thoại
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@id='email'] | //input[@name='email']")));
        emailInput.clear();
        emailInput.sendKeys("tester_automation_demo@gmail.com");
        System.out.println("+ Đã nhập email đăng nhập");

        // 3. Nhập Mật khẩu
        WebElement passInput = driver.findElement(
                By.xpath("//input[@id='pass'] | //input[@name='pass']"));
        passInput.clear();
        passInput.sendKeys("MatKhauThuNghiem123@");
        System.out.println("+ Đã nhập mật khẩu");

        // 4. Bấm nút Đăng nhập
        WebElement loginBtn = driver.findElement(
                By.xpath("//button[@name='login'] | //button[@type='submit']"));
        loginBtn.click();
        System.out.println("+ Đã bấm nút Đăng nhập");

        Thread.sleep(3000);
        System.out.println("=> Tiêu đề sau đăng nhập: " + driver.getTitle());

        driver.quit();
        System.out.println("+ Đã đóng trình duyệt.");
        System.out.println(">>> [BÀI 3 - LAB 4.2] Hoàn thành kiểm thử Facebook Login!");
    }
}

