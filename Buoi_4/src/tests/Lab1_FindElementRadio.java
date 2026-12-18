package tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 4 - LAB 1
 * Yêu cầu đề bài:
 * - Dùng hàm findElement để thực hiện:
 *   + Điều hướng đến trang http://demo.guru99.com/test/ajax.html
 *   + Click chuột vào option radio "Yes" (hoặc "No")
 *   + Click vào nút "Check" (By.id("buttoncheck"))
 * ==============================================================================
 */
public class Lab1_FindElementRadio extends BaseTest {

    @Test
    public void testFindElementRadioAndCheck() throws InterruptedException {
        System.out.println(">>> [BÀI 4 - LAB 1] Bắt đầu kiểm thử findElement với Radio Button...");

        // 1. Điều hướng đến trang thực hành
        String url = "https://demo.guru99.com/test/ajax.html";
        driver.get(url);
        System.out.println("+ Đã truy cập: " + url);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Click chuột vào option radio "Yes" bằng findElement(By.id("yes"))
        WebElement radioYes = wait.until(ExpectedConditions.elementToBeClickable(By.id("yes")));
        radioYes.click();
        System.out.println("+ Đã chọn radio 'Yes'. Trạng thái isSelected: " + radioYes.isSelected());
        Assert.assertTrue(radioYes.isSelected(), "Radio button 'Yes' phải được chọn!");

        // 3. Click vào Check Button bằng findElement(By.id("buttoncheck"))
        WebElement checkButton = driver.findElement(By.id("buttoncheck"));
        checkButton.click();
        System.out.println("+ Đã click nút 'Check' (buttoncheck).");

        // 4. Lấy kết quả hiển thị
        WebElement resultText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("radiobutton")));
        String message = resultText.getText();
        System.out.println("=> Kết quả sau khi bấm Check: " + message);
        Assert.assertTrue(message.contains("Yes"), "Thông báo phản hồi phải chứa giá trị 'Yes'!");

        Thread.sleep(1500);
        System.out.println(">>> [BÀI 4 - LAB 1] Hoàn thành Lab 1!");
    }

    // Phương thức main cho phép chạy trực tiếp từ Eclipse (Ctrl+F11)
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/ajax.html");
        
        WebElement radioYes = driver.findElement(By.id("yes"));
        radioYes.click();
        System.out.println("Radio Yes selected: " + radioYes.isSelected());

        driver.findElement(By.id("buttoncheck")).click();
        Thread.sleep(1000);

        WebElement result = driver.findElement(By.className("radiobutton"));
        System.out.println("Result: " + result.getText());

        driver.quit();
    }
}
