package tests;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 6 - LAB 3: XỬ LÝ CÁC DẠNG JAVASCRIPT ALERT
 * Yêu cầu đề bài:
 * - Thử nghiệm xử lý Alert (Simple Alert, Confirm Alert, Prompt Alert):
 *   1. Simple Alert: switchTo().alert().accept(), getText()
 *   2. Confirm Alert: switchTo().alert().dismiss() (Cancel) & accept() (OK)
 *   3. Prompt Alert: switchTo().alert().sendKeys("text") & accept()
 * ==============================================================================
 */
public class Lab3_AlertHandlingTest extends BaseTest {

    @Test(priority = 1, description = "Kiểm thử Simple Alert, Confirm Alert và Prompt Alert")
    public void testAllAlertTypes() throws InterruptedException {
        System.out.println(">>> [BÀI 6 - LAB 3] Bắt đầu kiểm thử xử lý JavaScript Alert...");
        
        // Thử nghiệm trên Guru99 Delete Customer & JavaScript Alert Demo
        driver.get("https://demo.guru99.com/test/delete_customer.php");
        Thread.sleep(2000); // Dừng 2s để quan sát trang web vừa mở
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. CONFIRM ALERT (Xác nhận Có/Không - OK/Cancel)
        WebElement cusIdInput = driver.findElement(By.name("cusid"));
        cusIdInput.sendKeys("53920");
        System.out.println("+ Đã nhập Customer ID: 53920");
        Thread.sleep(1500); // Dừng để quan sát đã điền mã khách hàng

        driver.findElement(By.name("submit")).click();

        // Chờ Alert đầu tiên xuất hiện: "Do you really want to delete this Customer?"
        Alert confirmAlert = wait.until(ExpectedConditions.alertIsPresent());
        String alertMsg1 = confirmAlert.getText();
        System.out.println("+ [Confirm Alert 1] Thông báo: " + alertMsg1);
        Assert.assertTrue(alertMsg1.contains("delete this Customer"));
        Thread.sleep(2500); // Dừng 2.5s để người dùng đọc thông báo trên Confirm Alert

        // Thử nghiệm Dismiss (Cancel)
        confirmAlert.dismiss();
        System.out.println("+ Đã bấm 'Cancel' (dismiss) trên Alert!");
        Thread.sleep(1500);

        // Bấm Submit lại để thử nghiệm Accept (OK)
        driver.findElement(By.name("submit")).click();
        Alert confirmAlert2 = wait.until(ExpectedConditions.alertIsPresent());
        Thread.sleep(1500); // Dừng quan sát Alert xuất hiện lại
        confirmAlert2.accept();
        System.out.println("+ Đã bấm 'OK' (accept) trên Alert!");

        // Alert thứ 2 thông báo: "Customer Successfully Delete!"
        Alert simpleAlert = wait.until(ExpectedConditions.alertIsPresent());
        String alertMsg2 = simpleAlert.getText();
        System.out.println("+ [Simple Alert 2] Thông báo: " + alertMsg2);
        Assert.assertTrue(alertMsg2.contains("Successfully"));
        Thread.sleep(2500); // Dừng 2.5s để quan sát Simple Alert thứ hai
        simpleAlert.accept();
        System.out.println("+ Đã bấm 'OK' đóng Simple Alert.");
        Thread.sleep(1500);

        // 2. PROMPT ALERT (Nhập dữ liệu vào Alert rồi bấm OK)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.promptResult = prompt('Vui lòng nhập tên của bạn:', 'Antigravity Tester');");

        Alert promptAlert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("+ [Prompt Alert] Tiêu đề prompt: " + promptAlert.getText());
        Thread.sleep(2000); // Dừng 2s để quan sát hộp thoại Prompt Alert xuất hiện

        String inputTest = "Nguyen Van A - Tester";
        promptAlert.sendKeys(inputTest);
        Thread.sleep(2000); // Dừng 2s để quan sát giá trị gửi vào Prompt
        promptAlert.accept();
        System.out.println("+ Đã gửi nội dung '" + inputTest + "' và accept Prompt Alert.");

        Object result = js.executeScript("return window.promptResult;");
        System.out.println("=> Giá trị nhận được sau Prompt Alert: " + result);
        Assert.assertNotNull(result);

        Thread.sleep(2500); // Dừng 2.5s trước khi hoàn thành
        System.out.println("=> PASSED: Đã hoàn thành xử lý 3 loại Alert (Simple, Confirm, Prompt)!");
    }
}
