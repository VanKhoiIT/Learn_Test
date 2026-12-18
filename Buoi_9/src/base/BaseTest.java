package base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;
import utils.WebmailMockServer;

/**
 * Lớp BaseTest cho Buổi 9 tích hợp:
 * 1. Đọc cấu hình từ file config.properties
 * 2. Khởi tạo và dừng WebmailMockServer
 * 3. Quản lý vòng đời WebDriver cho Data-Driven Testing
 */
public class BaseTest {
    protected WebDriver driver;
    protected String baseUrl;

    @BeforeSuite
    public void beforeSuite() {
        // Khởi động server Webmail nhúng phục vụ các kịch bản Gmail AUT
        WebmailMockServer.startServer();
    }

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        int implicitWait = ConfigReader.getIntProperty("implicitWait", 10);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        baseUrl = WebmailMockServer.BASE_URL;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        WebmailMockServer.stopServer();
    }
}
