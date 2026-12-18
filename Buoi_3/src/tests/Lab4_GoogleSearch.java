package tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 3 - LAB 4.1: TÌM KIẾM VÀ PHÁT NHẠC TRÊN YOUTUBE
 * Yêu cầu:
 * 1. Truy cập vào YouTube (https://www.youtube.com)
 * 2. Tìm kiếm tên bài hát: "cry for me"
 * 3. Chọn 1 bài hát trong danh sách kết quả và bấm phát nhạc
 * ==============================================================================
 */
public class Lab4_GoogleSearch {

    public static void main(String[] args) throws InterruptedException {
        System.out.println(">>> [BÀI 3 - LAB 4.1] Tự động tìm kiếm và phát bài hát 'cry for me' trên YouTube...");

        // 1. Khởi tạo ChromeDriver và phóng to màn hình
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 2. Truy cập vào trang YouTube
        System.out.println("+ 1. Đang mở YouTube (https://www.youtube.com)...");
        driver.get("https://www.youtube.com");
        Thread.sleep(2000);

        // 3. Tìm ô Search và nhập từ khóa "cry for me"
        System.out.println("+ 2. Đang nhập từ khóa tìm kiếm: 'cry for me'...");
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@name='search_query' or @id='search']")));
        searchBox.click();
        searchBox.clear();
        searchBox.sendKeys("cry for me", Keys.ENTER);

        // 4. Chọn và bấm vào 1 bài hát trong kết quả tìm kiếm
        System.out.println("+ 3. Đang chọn bài hát trong kết quả tìm kiếm...");
        WebElement songItem = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//ytd-video-renderer//a[@id='video-title'] | //a[contains(@href,'/watch?v=') and @id='video-title']")));

        String songTitle = songItem.getAttribute("title");
        if (songTitle == null || songTitle.isEmpty()) {
            songTitle = songItem.getText();
        }
        System.out.println("----------------------------------------------------------");
        System.out.println("=> ĐÃ CHỌN BÀI HÁT: " + songTitle);
        System.out.println("----------------------------------------------------------");

        songItem.click();

        // 5. Chờ bài hát phát
        System.out.println("+ 4. Đang phát nhạc...");
        wait.until(ExpectedConditions.urlContains("watch"));

        // Để nhạc phát trong 10 giây cho bạn thưởng thức
        Thread.sleep(10000);

        System.out.println("=> Đang phát: " + driver.getTitle());
        System.out.println("=> Link YouTube: " + driver.getCurrentUrl());

        // 6. Đóng trình duyệt
        driver.quit();
        System.out.println("+ Đã đóng trình duyệt.");
        System.out.println(">>> [BÀI 3 - LAB 4.1] Hoàn thành phát bài hát 'cry for me'!");
    }
}
