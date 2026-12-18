package com.suite2;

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
 * BÀI THỰC HÀNH SỐ 5 - LAB 2: SUITE 2 (SNAPDEAL)
 * Package: com.suite2
 * Class: Snapdeal.java
 * ==============================================================================
 */
public class Snapdeal {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setupSuite2() {
        System.out.println(">>> [SUITE 2 - SNAPDEAL] Khởi tạo trình duyệt cho Suite 2...");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test(priority = 1, description = "Mở website Snapdeal và kiểm tra trang chủ")
    public void openSnapdealHomePage() throws InterruptedException {
        System.out.println("+ [Snapdeal] Đang mở trang web https://www.snapdeal.com...");
        driver.get("https://www.snapdeal.com");
        Thread.sleep(2000);

        String title = driver.getTitle();
        System.out.println("+ [Snapdeal] Tiêu đề trang: " + title);
        
        boolean hasSnapdeal = title.toLowerCase().contains("snapdeal");
        Assert.assertTrue(hasSnapdeal);
        Thread.sleep(2000);
    }

    @Test(priority = 2, description = "Tìm kiếm sản phẩm trên Snapdeal")
    public void searchProductOnSnapdeal() throws InterruptedException {
        System.out.println("+ [Snapdeal] Đang tìm kiếm sản phẩm 'Watch'...");
        
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@id='inputValEnter' or @name='keyword']")));
        searchInput.clear();
        searchInput.sendKeys("Watch");
        Thread.sleep(1500);
        searchInput.sendKeys(Keys.ENTER);

        Thread.sleep(2500);
        String currentUrl = driver.getCurrentUrl();
        System.out.println("+ [Snapdeal] URL kết quả tìm kiếm: " + currentUrl);

        boolean isWatchFound = currentUrl.contains("Watch") || driver.getTitle().contains("Watch");
        Assert.assertTrue(isWatchFound);
    }

    @Test(priority = 3, description = "Mở giỏ hàng Snapdeal và kiểm tra trạng thái")
    public void verifySnapdealCart() throws InterruptedException {
        System.out.println("+ [Snapdeal] Kiểm tra biểu tượng và trang giỏ hàng...");
        driver.get("https://www.snapdeal.com/cart");
        Thread.sleep(2500);

        System.out.println("+ [Snapdeal] URL giỏ hàng: " + driver.getCurrentUrl());
        boolean isCartValid = driver.getCurrentUrl().contains("cart");
        Assert.assertTrue(isCartValid);
        
        System.out.println("+ [Snapdeal] PASSED: Chức năng giỏ hàng Snapdeal hoạt động bình thường!");
        Thread.sleep(2500);
    }

    @AfterClass(alwaysRun = true)
    public void tearDownSuite2() {
        if (driver != null) {
            driver.quit();
            System.out.println("+ [SUITE 2 - SNAPDEAL] Đã đóng trình duyệt Suite 2.");
        }
    }
}
