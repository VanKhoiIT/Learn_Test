package tests;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 6 - LAB 4: XỬ LÝ CỬA SỔ BẬT LÊN (POPUP WINDOW) & MULTIPLE TABS
 * Yêu cầu đề bài:
 * - Lấy ID cửa sổ cha bằng driver.getWindowHandle()
 * - Mở cửa sổ popup con và lấy tập hợp các ID bằng driver.getWindowHandles()
 * - Chuyển quyền điều khiển bằng driver.switchTo().window(...)
 * - Thực hiện thao tác trong popup, đóng popup (driver.close())
 * - Chuyển quyền điều khiển trở lại cửa sổ chính ban đầu
 * ==============================================================================
 */
public class Lab4_PopupWindowTest extends BaseTest {

    @Test(priority = 1, description = "Kiểm thử chuyển đổi giữa nhiều cửa sổ Window/Tab")
    public void testSwitchPopupWindow() throws InterruptedException {
        System.out.println(">>> [BÀI 6 - LAB 4] Bắt đầu kiểm thử Popup Window...");
        driver.get("https://demo.guru99.com/popup.php");
        Thread.sleep(2000); // Dừng 2s để quan sát trang web cha ban đầu

        // 1. Lưu lại định danh (handle) của cửa sổ cha ban đầu
        String mainWindowHandle = driver.getWindowHandle();
        System.out.println("+ [Parent Window] ID: " + mainWindowHandle);

        // 2. Click vào link "Click Here" để mở cửa sổ con (popup)
        WebElement clickHereLink = driver.findElement(By.xpath("//a[contains(text(),'Click Here')]"));
        clickHereLink.click();
        Thread.sleep(2500); // Dừng 2.5s để quan sát cửa sổ/Tab con mới bật lên trên màn hình!

        // 3. Lấy tất cả các window handles đang mở
        Set<String> allWindowHandles = driver.getWindowHandles();
        System.out.println("+ Tổng số cửa sổ đang mở: " + allWindowHandles.size());
        Assert.assertTrue(allWindowHandles.size() >= 2, "Phải có ít nhất 2 cửa sổ!");

        // 4. Lặp qua các handle và chuyển sang cửa sổ con
        for (String handle : allWindowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);
                System.out.println("+ Đã chuyển sang cửa sổ con (Popup) ID: " + handle);
                Thread.sleep(1500); // Dừng để quan sát quyền điều khiển chuyển sang cửa sổ con
                break;
            }
        }

        // 5. Thao tác trên cửa sổ con: Nhập email đăng ký
        WebElement emailInput = driver.findElement(By.name("emailid"));
        emailInput.sendKeys("tester_window@test.com");
        System.out.println("+ Đã nhập email trong popup: tester_window@test.com");
        Thread.sleep(1500); // Dừng để quan sát đã điền email

        driver.findElement(By.name("btnLogin")).click();
        Thread.sleep(2500); // Dừng 2.5s để quan sát kết quả trả về trong cửa sổ popup

        System.out.println("+ Tiêu đề popup sau khi submit: " + driver.getTitle());

        // 6. Đóng cửa sổ con hiện tại
        driver.close();
        System.out.println("+ Đã đóng cửa sổ con (driver.close())");
        Thread.sleep(1500); // Dừng để quan sát cửa sổ con đã biến mất

        // 7. Chuyển quyền điều khiển trở lại cửa sổ chính ban đầu
        driver.switchTo().window(mainWindowHandle);
        System.out.println("+ Đã quay trở lại cửa sổ chính ban đầu. Tiêu đề: " + driver.getTitle());
        Assert.assertEquals(driver.getWindowHandle(), mainWindowHandle);

        Thread.sleep(3000); // Dừng 3s để quan sát trang chính ban đầu trước khi kết thúc
        System.out.println("=> PASSED: Thao tác xử lý Popup Window hoàn thành 100%!");
    }
}
