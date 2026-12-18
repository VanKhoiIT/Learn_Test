package com.suite1;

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
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 5 - LAB 2: SUITE 1 (FLIPKART)
 * Package: com.suite1
 * Class: Flipkart.java
 * ==============================================================================
 */
public class Flipkart {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setupSuite1() {
        System.out.println(">>> [SUITE 1 - FLIPKART] Khởi tạo trình duyệt cho Suite 1...");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test(priority = 1, description = "Mở website Flipkart và kiểm tra trang chủ")
    public void openFlipkartHomePage() throws InterruptedException {
        System.out.println("+ [Flipkart] Đang mở trang web https://www.flipkart.com...");
        driver.get("https://www.flipkart.com");
        Thread.sleep(2000);

        // Đóng popup đăng nhập nếu có
        try {
            WebElement closeLoginBtn = driver.findElement(By.xpath("//span[@role='button' and text()='✕'] | //button[contains(text(),'✕')]"));
            closeLoginBtn.click();
            System.out.println("+ [Flipkart] Đã đóng popup đăng nhập.");
            Thread.sleep(1000);
        } catch (Exception ignored) {
        }

        String title = driver.getTitle();
        System.out.println("+ [Flipkart] Tiêu đề trang: " + title);
        
        boolean hasFlipkart = title.toLowerCase().contains("flipkart");
        Assert.assertTrue(hasFlipkart);
        Thread.sleep(2000);
    }

    @Test(priority = 2, description = "Tìm kiếm sản phẩm trên Flipkart")
    public void searchProductOnFlipkart() throws InterruptedException {
        System.out.println("+ [Flipkart] Đang tìm kiếm sản phẩm 'Headphones'...");
        
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[contains(@title,'Search') or @name='q']")));
        searchInput.clear();
        searchInput.sendKeys("Headphones");
        Thread.sleep(1500);
        searchInput.sendKeys(Keys.ENTER);

        Thread.sleep(2500);
        String currentUrl = driver.getCurrentUrl();
        System.out.println("+ [Flipkart] URL kết quả tìm kiếm: " + currentUrl);

        boolean isResultValid = currentUrl.contains("q=Headphones") || driver.getTitle().contains("Headphones");
        Assert.assertTrue(isResultValid);
    }

    @Test(priority = 3, description = "Truy cập giỏ hàng và kiểm tra trạng thái")
    public void verifyCartFunctionality() throws InterruptedException {
        System.out.println("+ [Flipkart] Điều hướng vào giỏ hàng (Cart)...");
        driver.get("https://www.flipkart.com/viewcart");
        Thread.sleep(3000);

        String cartTitle = driver.getTitle();
        System.out.println("+ [Flipkart] Tiêu đề trang giỏ hàng: " + cartTitle);

        boolean isCartPage = cartTitle.toLowerCase().contains("cart") || driver.getCurrentUrl().contains("cart");
        Assert.assertTrue(isCartPage);
        System.out.println("+ [Flipkart] PASSED: Chức năng giỏ hàng đã được xác thực!");
        Thread.sleep(2500);
    }

    @AfterClass(alwaysRun = true)
    public void tearDownSuite1() {
        if (driver != null) {
            driver.quit();
            System.out.println("+ [SUITE 1 - FLIPKART] Đã đóng trình duyệt Suite 1.");
        }
    }
}
