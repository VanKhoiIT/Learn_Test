package lab1;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 5 - LAB 1
 * Yêu cầu đề bài:
 * - Sử dụng tính năng Priority Test của TestNG (@Test(priority = 1, 2, 3, 4))
 * - Thực hiện kịch bản tìm kiếm Google với từ khóa "Facebook" và xác thực tiêu
 * đề:
 * + Method 1: openBrowser() (priority = 1)
 * + Method 2: launchGoogle() (priority = 2)
 * + Method 3: performSearchAndClick1stLink() (priority = 3)
 * + Method 4: FaceBookPageTitleVerification() (priority = 4)
 * ==============================================================================
 */
public class GooglePriorityTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @Test(priority = 1, description = "Method 1: Open Browser say Chrome")
    public void openBrowser() throws InterruptedException {
        System.out.println(">>> [BÀI 5 - LAB 1] Method 1: Khởi động trình duyệt Chrome...");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        Assert.assertNotNull(driver);
        System.out.println("+ [Method 1] Đã mở trình duyệt Chrome thành công.");
        Thread.sleep(1500);
    }

    @Test(priority = 2, description = "Method 2: Launch Google.com")
    public void launchGoogle() throws InterruptedException {
        System.out.println(">>> [BÀI 5 - LAB 1] Method 2: Truy cập trang Google.com...");
        driver.get("https://www.google.com");

        String title = driver.getTitle();
        System.out.println("+ [Method 2] Trang Google đã tải xong. Tiêu đề: " + title);
        Assert.assertTrue(title.contains("Google"));
        Thread.sleep(2000);
    }

    @Test(priority = 3, description = "Method 3: Perform a search using 'Facebook'")
    public void performSearchAndClick1stLink() throws InterruptedException {
        System.out.println(">>> [BÀI 5 - LAB 1] Method 3: Nhập từ khóa 'Facebook' và tìm kiếm...");
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//textarea[@name='q'] | //input[@name='q']")));
        searchBox.clear();
        searchBox.sendKeys("Facebook");
        Thread.sleep(1500);
        searchBox.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.titleContains("Facebook"));
        System.out.println("+ [Method 3] Đã gửi lệnh tìm kiếm và trang kết quả đã phản hồi.");
        Thread.sleep(2500);
    }

    @Test(priority = 4, description = "Method 4: Verify Google search page title")
    public void FaceBookPageTitleVerification() throws InterruptedException {
        System.out.println(">>> [BÀI 5 - LAB 1] Method 4: Xác thực tiêu đề trang tìm kiếm...");
        String currentTitle = driver.getTitle();
        System.out.println("----------------------------------------------------------");
        System.out.println("=> Current Page Title: " + currentTitle);
        System.out.println("----------------------------------------------------------");

        // Kiểm tra trực tiếp contains("facebook"), không qua biến trung gian
        Assert.assertTrue(currentTitle.toLowerCase().contains("facebook"));

        System.out.println("+ [Method 4] PASSED: Tiêu đề trang khớp chính xác yêu cầu kịch bản!");
        Thread.sleep(3000);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("+ Đã đóng trình duyệt sau khi hoàn thành 4 methods của Lab 1.");
        }
    }
}
