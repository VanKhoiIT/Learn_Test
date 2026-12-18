package SeleniumTest;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 2 - LAB 2
 * Yêu cầu đề bài:
 * - Khởi tạo trình duyệt Chrome bằng Selenium WebDriver
 * - Phóng to toàn màn hình trình duyệt (maximize)
 * - Thiết lập thời gian chờ ngầm định (implicitlyWait)
 * - Mở trang web http://www.google.com
 * - Điều hướng sang website https://opensource-demo.orangehrmlive.com/
 * - Lấy tiêu đề website (getTitle) và in ra console
 * - Đóng trình duyệt sau khi hoàn thành (quit)
 * ==============================================================================
 */
public class Lab2_InitBrowser {

    public static void main(String[] args) throws InterruptedException {
        System.out.println(">>> [LAB 2] Bắt đầu khởi tạo và kiểm thử môi trường Selenium WebDriver...");
        
        // 1. Tự động tải và cấu hình ChromeDriver
        WebDriverManager.chromedriver().setup();

        // 2. Khởi tạo đối tượng WebDriver với ChromeDriver
        WebDriver driver = new ChromeDriver();

        // 3. Phóng to toàn màn hình trình duyệt
        driver.manage().window().maximize();

        // 4. Thiết lập thời gian chờ ngầm định
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        // 5. Mở trang Google
        System.out.println("+ Đang mở trang web: http://www.google.com");
        driver.get("http://www.google.com");
        Thread.sleep(1500);

        // 6. Điều hướng sang website OrangeHRM Demo theo yêu cầu thực hành
        String targetUrl = "https://opensource-demo.orangehrmlive.com/";
        System.out.println("+ Đang điều hướng (navigate) sang: " + targetUrl);
        driver.navigate().to(targetUrl);
        Thread.sleep(2000);

        // 7. Lấy tiêu đề website và in ra console
        String pageTitle = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();
        System.out.println("----------------------------------------------------------");
        System.out.println("=> Tiêu đề website là : " + pageTitle);
        System.out.println("=> URL hiện tại       : " + currentUrl);
        System.out.println("----------------------------------------------------------");

        Thread.sleep(2000);

        // 8. Đóng trình duyệt
        driver.quit();
        System.out.println("+ Đã đóng trình duyệt.");
        System.out.println(">>> [LAB 2] Hoàn thành bài thực hành số 2 - Lab 2!");
    }
}
