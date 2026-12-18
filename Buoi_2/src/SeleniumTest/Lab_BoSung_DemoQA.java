package SeleniumTest;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 2 - PHẦN BỔ SUNG & MỞ RỘNG
 * Yêu cầu đề bài:
 * - Modify code, tạo class mới navigate đến một website khác (https://demoqa.com/)
 * - Quan sát giao diện và kiểm tra các thông tin: Title, URL, Page Source
 * ==============================================================================
 */
public class Lab_BoSung_DemoQA {

    public static void main(String[] args) throws InterruptedException {
        System.out.println(">>> [BỔ SUNG] Điều hướng đến website DemoQA (https://demoqa.com/)...");

        // 1. Cấu hình WebDriverManager và khởi tạo Chrome
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // 2. Tối ưu hóa kích thước cửa sổ
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // 3. Mở website demoqa.com
        String url = "https://demoqa.com/";
        System.out.println("+ Đang kết nối tới: " + url);
        driver.get(url);
        Thread.sleep(2000);

        // 4. Lấy thông tin trang web
        String title = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();
        int pageSourceLength = driver.getPageSource() != null ? driver.getPageSource().length() : 0;

        System.out.println("==========================================================");
        System.out.println(" THÔNG TIN TRANG WEB DEMOQA:");
        System.out.println("==========================================================");
        System.out.println("1. Tiêu đề (Page Title)       : " + title);
        System.out.println("2. Địa chỉ URL (Current URL) : " + currentUrl);
        System.out.println("3. Độ dài HTML (Page Source) : " + pageSourceLength + " ký tự");
        System.out.println("==========================================================");

        Thread.sleep(2000);

        // 5. Đóng trình duyệt
        driver.quit();
        System.out.println("+ Đã đóng trình duyệt.");
        System.out.println(">>> [BỔ SUNG] Hoàn thành bài mở rộng!");
    }
}
