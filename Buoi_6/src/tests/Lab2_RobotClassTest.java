package tests;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 6 - LAB 2: MÔ PHỎNG PHẦN CỨNG BẰNG ROBOT CLASS
 * Yêu cầu đề bài:
 * - Ứng dụng lớp java.awt.Robot để điều khiển bàn phím và chuột cấp hệ thống:
 * 1. Mô phỏng gõ phím, copy/paste văn bản qua Clipboard bằng Ctrl + V
 * 2. Nhấn phím Enter cấp hệ điều hành
 * 3. Cuộn chuột bằng mouseWheel
 * ==============================================================================
 */
public class Lab2_RobotClassTest extends BaseTest {

    @Test(priority = 1, description = "Mô phỏng Paste clipboard và nhấn Enter bằng Robot class")
    public void testRobotKeyboardEvents() throws Exception {
        System.out.println(">>> [BÀI 6 - LAB 2] Kiểm thử mô phỏng sự kiện bàn phím qua Robot Class...");
        driver.get("https://www.google.com");
        Thread.sleep(2000); // Dừng 2s quan sát trang Google tải xong

        WebElement searchBox = driver.findElement(By.xpath("//textarea[@name='q'] | //input[@name='q']"));
        searchBox.click();
        Thread.sleep(1000);

        // 1. Sao chép nội dung vào Clipboard của hệ điều hành
        String textToPaste = "Robot Class in Selenium Java";
        StringSelection stringSelection = new StringSelection(textToPaste);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);

        // 2. Khởi tạo đối tượng Robot
        Robot robot = new Robot();
        robot.setAutoDelay(200);

        // 3. Mô phỏng phím tắt dán: Ctrl + V
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        System.out.println("+ [Robot] Đã thực hiện nhấn tổ hợp phím Ctrl + V!");
        Thread.sleep(2000); // Dừng 2s để quan sát văn bản vừa dán vào ô tìm kiếm

        // 4. Mô phỏng nhấn phím Enter
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        System.out.println("+ [Robot] Đã thực hiện nhấn phím ENTER để tìm kiếm!");
        Thread.sleep(3000); // Dừng 3s để trang kết quả tìm kiếm Google tải lên đầy đủ

        // 5. Xác nhận trang kết quả
        String currentTitle = driver.getTitle();
        System.out.println("=> Tiêu đề sau khi Robot nhấn Enter: " + currentTitle);
        Assert.assertTrue(currentTitle.toLowerCase().contains("robot"), "Trang tìm kiếm phải phản hồi từ khóa Robot");

        // 6. Mô phỏng cuộn chuột xuống bằng Robot mouseWheel
        robot.mouseWheel(5); // cuộn xuống 5 nấc
        System.out.println("+ [Robot] Đã thực hiện cuộn con lăn chuột xuống (mouseWheel 5).");
        Thread.sleep(2000); // Dừng 2s để quan sát trang web cuộn xuống

        robot.mouseWheel(-5); // cuộn ngược lại lên trên
        System.out.println("+ [Robot] Đã thực hiện cuộn con lăn chuột lên lại.");
        Thread.sleep(2500); // Dừng 2.5s trước khi hoàn thành

        System.out.println("=> PASSED: Kiểm thử Robot class thành công 100%!");
    }
}
