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
import utils.ShopeeMockServer;

/**
 * Lớp BaseTest cho Buổi 10 quản lý WebDriver và tích hợp chụp ảnh màn hình khi
 * có lỗi.
 */
public class BaseTest {
    protected WebDriver driver;
    protected String shopeeUrl;

    @BeforeSuite
    public void beforeSuite() {
        ShopeeMockServer.startServer();
    }

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        shopeeUrl = ShopeeMockServer.BASE_URL;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        ShopeeMockServer.stopServer();
    }

    public WebDriver getDriver() {
        return driver;
    }
}
