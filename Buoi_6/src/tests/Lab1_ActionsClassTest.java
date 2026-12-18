package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 6 - LAB 1: THAO TÁC NÂNG CAO VỚI LỚP ACTIONS
 * Yêu cầu đề bài:
 * - Sử dụng các phương thức của Actions class thay thế các hàm cơ bản:
 *   1. Right click (contextClick)
 *   2. Double click (doubleClick)
 *   3. Drag and Drop (kéo và thả)
 *   4. Mouse Hover (moveToElement)
 *   5. Tổ hợp phím viết hoa (keyDown/keyUp với Keys.SHIFT)
 * ==============================================================================
 */
public class Lab1_ActionsClassTest extends BaseTest {

    /**
     * Test case 1: Chuột phải (Context Click) và Nhấp đúp chuột (Double Click)
     */
    @Test(priority = 1, description = "Kiểm thử Right Click và Double Click bằng Actions class")
    public void testRightClickAndDoubleClick() throws InterruptedException {
        System.out.println(">>> [BÀI 6 - LAB 1.1] Kiểm thử Context Click & Double Click...");
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        Thread.sleep(2000); // Dừng 2s để quan sát trang vừa tải

        Actions actions = new Actions(driver);

        // 1. Right Click (Chuột phải) vào nút "right click me"
        WebElement rightClickBtn = driver.findElement(By.xpath("//span[contains(@class,'context-menu-one')]"));
        actions.contextClick(rightClickBtn).perform();
        System.out.println("+ [Actions] Đã thực hiện contextClick (chuột phải).");
        Thread.sleep(2000); // Dừng 2s để quan sát menu chuột phải hiển thị

        // Chọn menu item "Edit" trong context menu
        WebElement editOption = driver.findElement(By.xpath("//span[text()='Edit']"));
        Assert.assertTrue(editOption.isDisplayed(), "Menu item 'Edit' phải xuất hiện sau khi chuột phải!");
        editOption.click();
        Thread.sleep(1500); // Dừng 1.5s để quan sát Alert xuất hiện sau khi chọn Edit

        // Xử lý Alert xuất hiện sau khi click Edit
        driver.switchTo().alert().accept();
        System.out.println("+ [Actions] Đã chấp nhận Alert từ chuột phải.");
        Thread.sleep(1500);

        // 2. Double Click (Nhấp đúp chuột) vào nút "Double-Click Me To See Alert"
        WebElement doubleClickBtn = driver.findElement(By.xpath("//button[contains(text(),'Double-Click')]"));
        actions.doubleClick(doubleClickBtn).perform();
        System.out.println("+ [Actions] Đã thực hiện doubleClick.");
        Thread.sleep(2000); // Dừng 2s để quan sát Alert do double click sinh ra

        // Xác nhận alert từ double click
        String alertText = driver.switchTo().alert().getText();
        System.out.println("=> Alert từ double click: " + alertText);
        Assert.assertTrue(alertText.contains("double clicked"), "Nội dung alert phải báo double clicked!");
        driver.switchTo().alert().accept();
        Thread.sleep(2000); // Dừng 2s trước khi kết thúc test case 1

        System.out.println("=> PASSED: Right click và Double click thành công!");
    }

    /**
     * Test case 2: Kéo và thả phần tử (Drag and Drop)
     */
    @Test(priority = 2, description = "Kiểm thử Kéo và Thả (Drag and Drop) bằng Actions class")
    public void testDragAndDrop() throws InterruptedException {
        System.out.println(">>> [BÀI 6 - LAB 1.2] Kiểm thử Drag and Drop...");
        driver.get("https://demo.guru99.com/test/drag_drop.html");
        Thread.sleep(2000); // Dừng 2s để quan sát bảng kéo thả

        Actions actions = new Actions(driver);

        // Phần tử nguồn: Nút "BANK" (id="credit2")
        WebElement sourceBank = driver.findElement(By.xpath("//li[@id='credit2']/a"));

        // Phần tử đích: Ô "DEBIT SIDE - Account" (id="bank")
        WebElement targetAccount = driver.findElement(By.xpath("//ol[@id='bank']/li"));

        // Kéo BANK thả vào DEBIT SIDE Account
        actions.dragAndDrop(sourceBank, targetAccount).perform();
        System.out.println("+ [Actions] Đã kéo 'BANK' thả vào ô 'Account'!");
        Thread.sleep(2000); // Dừng 2s để quan sát thẻ BANK đã nằm gọn trong ô Account

        // Phần tử nguồn số tiền: "5000" (id="fourth")
        WebElement source5000 = driver.findElement(By.xpath("//li[@id='fourth']/a"));
        WebElement targetAmount = driver.findElement(By.xpath("//ol[@id='amt7']/li"));

        // Kéo 5000 thả vào ô DEBIT SIDE Amount
        actions.dragAndDrop(source5000, targetAmount).perform();
        System.out.println("+ [Actions] Đã kéo số tiền '5000' thả vào ô 'Amount'!");
        Thread.sleep(2500); // Dừng 2.5s để quan sát cả 2 mục đã được kéo thả thành công

        System.out.println("=> PASSED: Thao tác Drag and Drop thành công!");
    }

    /**
     * Test case 3: Tổ hợp phím Actions (Nhấn giữ SHIFT gõ chữ hoa)
     */
    @Test(priority = 3, description = "Kiểm thử tổ hợp phím nhấn giữ Shift viết hoa bằng Actions")
    public void testKeyboardShiftActions() throws InterruptedException {
        System.out.println(">>> [BÀI 6 - LAB 1.3] Kiểm thử tổ hợp phím Actions...");
        driver.get("https://www.google.com");
        Thread.sleep(2000); // Dừng 2s để quan sát trang Google

        Actions actions = new Actions(driver);
        WebElement searchBox = driver.findElement(By.xpath("//textarea[@name='q'] | //input[@name='q']"));

        // Nhấn phím Shift -> gõ chữ thường nhưng thành HOA -> thả phím Shift
        actions.moveToElement(searchBox)
               .click()
               .keyDown(Keys.SHIFT)
               .sendKeys("automation testing with actions")
               .keyUp(Keys.SHIFT)
               .perform();

        Thread.sleep(2500); // Dừng 2.5s để quan sát dòng chữ HOA vừa tự động nhập

        String typedValue = searchBox.getAttribute("value");
        System.out.println("=> Giá trị đã nhập qua Actions Shift: " + typedValue);
        Assert.assertEquals(typedValue, "AUTOMATION TESTING WITH ACTIONS");
        Thread.sleep(2000); // Dừng 2s trước khi đóng trình duyệt

        System.out.println("=> PASSED: Thao tác tổ hợp phím Actions thành công!");
    }
}
