package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import io.github.bonigarcia.wdm.WebDriverManager;
import listeners.TestListener;
import utils.ConfigReader;

/**
 * ==============================================================================
 * BÀI TẬP THÊM - BASE TEST (CẤU TRÚC GIỐNG HỆT TONG_HOP)
 * - Đọc URL và implicitWait từ config.properties
 * - Tắt popup Save password / Save address của Chrome bằng ChromeOptions
 * - Gắn @Listeners(TestListener.class) để ghi log & chụp ảnh lỗi cả khi chạy lẻ
 * ==============================================================================
 */
@Listeners(TestListener.class)
public class BaseTest {
    protected WebDriver driver;
    protected String baseUrl;

    @BeforeMethod
    public void setUp() {
        baseUrl = ConfigReader.getProperty("app.url", "https://opensource-demo.orangehrmlive.com/");
        int implicitWait = ConfigReader.getIntProperty("implicitWait", 10);

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("autofill.profile_enabled", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}

