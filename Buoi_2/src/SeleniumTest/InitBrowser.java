package SeleniumTest;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class InitBrowser {

    public static void main(String[] args) throws InterruptedException {
        // Tự động tải và thiết lập ChromeDriver bằng WebDriverManager
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        // Phóng to toàn màn hình trình duyệt
        driver.manage().window().maximize();

        // Thiết lập thời gian chờ ngầm định
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        // Mở trang Google
        driver.get("http://www.google.com");
        Thread.sleep(1000);

        // Điều hướng sang trang OrangeHRM
        driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(1000);

        // Lấy tiêu đề website và in ra console
        String title = driver.getTitle();
        System.out.println("Tieu de website la: " + title);

        // Dừng một chút rồi đóng trình duyệt
        Thread.sleep(2000);
        driver.quit();
    }
}
