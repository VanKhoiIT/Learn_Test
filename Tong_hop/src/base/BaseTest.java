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
 * TÍCH HỢP BUỔI 7 + 9 + 10 - BASE TEST
 * - Khởi tạo WebDriver và đọc cấu hình URL / Timeout từ config.properties (Buổi 9)
 * - Tắt popup "Save address?" / "Save password?" của Chrome bằng ChromeOptions
 * - Gắn @Listeners(TestListener.class) để ghi log & chụp ảnh khi Fail cả lúc chạy lẻ
 * ==============================================================================
 */
@Listeners(TestListener.class)
public class BaseTest {
    protected WebDriver driver;
    protected String baseUrl;

    @BeforeMethod
    public void setUp() {
        baseUrl = ConfigReader.getProperty("app.url", "https://automationexercise.com");
        int implicitWait = ConfigReader.getIntProperty("implicitWait", 10);

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("autofill.profile_enabled", false);            // Tắt popup "Save address?"
        prefs.put("credentials_enable_service", false);          // Tắt popup "Save password?"
        prefs.put("profile.password_manager_enabled", false);    // Tắt trình quản lý mật khẩu
        prefs.put("profile.password_manager_leak_detection", false); // Tắt cảnh báo lộ mật khẩu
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
