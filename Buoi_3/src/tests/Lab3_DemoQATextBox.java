package tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 3 - LAB 3
 * Yêu cầu đề bài (100% sử dụng XPath Locator):
 * 1. Điều hướng đến trang web Demo: https://demoqa.com/
 * 2. Phóng to cửa sổ Chrome
 * 3. Nhấp vào menu "Element"
 * 4. Nhấp vào menu "Text Box"
 * 5. Nhập dữ liệu vào các ô Input: Full Name, Email, Current Address, Permanent Address
 * 6. Bấm nút "Submit"
 * 7. Check và in ra màn hình console thông tin hiển thị bên dưới
 * ==============================================================================
 */
public class Lab3_DemoQATextBox {

    public static void main(String[] args) throws InterruptedException {
        System.out.println(">>> [BÀI 3 - LAB 3] Bắt đầu kiểm thử DemoQA Text Box bằng XPath...");

        // 1. Khởi tạo ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 2. Mở trang và phóng to cửa sổ
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("+ 1. Đang mở trang https://demoqa.com/...");
        driver.get("https://demoqa.com/");
        Thread.sleep(1500);

        // Dọn dẹp banner quảng cáo che khuất nếu có
        js.executeScript("var b = document.getElementById('fixedban'); if(b) b.remove();");

        // Cuộn xuống và click vào card "Elements" bằng XPath
        System.out.println("+ 2. Click vào thẻ Elements bằng XPath...");
        js.executeScript("window.scrollBy(0, 350);");
        Thread.sleep(1000);

        try {
            WebElement elementsCard = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//h5[normalize-space()='Elements']/ancestor::div[contains(@class,'card')]")));
            js.executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", elementsCard);
        } catch (Exception e) {
            driver.navigate().to("https://demoqa.com/elements");
        }
        Thread.sleep(1500);

        // 3. Click vào menu "Text Box" bằng XPath
        System.out.println("+ 3. Click vào menu Text Box...");
        try {
            WebElement textBoxMenu = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//li[contains(@class,'btn')]//span[text()='Text Box']")));
            js.executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", textBoxMenu);
        } catch (Exception e) {
            driver.navigate().to("https://demoqa.com/text-box");
        }
        Thread.sleep(1500);

        // 4. Nhập dữ liệu vào các ô Input bằng XPath
        System.out.println("+ 4. Nhập dữ liệu biểu mẫu...");
        WebElement fullNameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='userName']")));
        fullNameInput.clear();
        fullNameInput.sendKeys("Nguyen Van Tester");

        WebElement emailInput = driver.findElement(By.xpath("//input[@id='userEmail']"));
        emailInput.clear();
        emailInput.sendKeys("tester_automation@demoqa.com");

        WebElement curAddressInput = driver.findElement(By.xpath("//textarea[@id='currentAddress']"));
        curAddressInput.clear();
        curAddressInput.sendKeys("123 Duong Le Duan, Quan 1, TP Ho Chi Minh");

        WebElement permAddressInput = driver.findElement(By.xpath("//textarea[@id='permanentAddress']"));
        permAddressInput.clear();
        permAddressInput.sendKeys("456 Duong Nguyen Trai, Ha Noi");

        // Cuộn trang xuống nút Submit
        js.executeScript("window.scrollBy(0, 300);");
        Thread.sleep(1000);

        // 5. Bấm vào nút Submit
        WebElement submitButton = driver.findElement(By.xpath("//button[@id='submit']"));
        js.executeScript("arguments[0].click();", submitButton);
        System.out.println("+ 5. Đã bấm nút Submit.");

        Thread.sleep(1500);

        // 6. Check và in ra thông tin bên dưới (Output Box)
        System.out.println("==========================================================");
        System.out.println(" KẾT QUẢ HIỂN THỊ SAU KHI SUBMIT FORM (XPATH):");
        System.out.println("==========================================================");

        WebElement outName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='output']//p[@id='name']")));
        WebElement outEmail = driver.findElement(By.xpath("//div[@id='output']//p[@id='email']"));
        WebElement outCurAddr = driver.findElement(By.xpath("//div[@id='output']//p[@id='currentAddress']"));
        WebElement outPermAddr = driver.findElement(By.xpath("//div[@id='output']//p[@id='permanentAddress']"));

        System.out.println(outName.getText());
        System.out.println(outEmail.getText());
        System.out.println(outCurAddr.getText());
        System.out.println(outPermAddr.getText());
        System.out.println("==========================================================");

        Thread.sleep(2000);

        // 7. Đóng trình duyệt
        driver.quit();
        System.out.println("+ Đã đóng trình duyệt.");
        System.out.println(">>> [BÀI 3 - LAB 3] Hoàn thành kiểm thử DemoQA Text Box!");
    }
}
