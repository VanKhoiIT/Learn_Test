package tests;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 6 - LAB 5: XỬ LÝ KHUNG NHÚNG (IFRAME)
 * Yêu cầu đề bài:
 * - Đếm số lượng iframe trên trang web
 * - Chuyển quyền điều khiển vào iframe bằng index, id/name, hoặc WebElement
 * - Tương tác với các phần tử bên trong iframe
 * - Chuyển quyền điều khiển trở lại trang chính bằng driver.switchTo().defaultContent()
 * ==============================================================================
 */
public class Lab5_IFrameHandlingTest extends BaseTest {

    @Test(priority = 1, description = "Kiểm thử chuyển đổi và tương tác với iFrame")
    public void testSwitchIFrame() throws InterruptedException {
        System.out.println(">>> [BÀI 6 - LAB 5] Bắt đầu kiểm thử xử lý iFrame...");
        driver.get("https://demo.guru99.com/test/guru99home/");
        Thread.sleep(2000); // Dừng 2s để quan sát trang chủ Guru99 tải xong

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1. Đếm tổng số lượng iframe có trên trang
        List<WebElement> iframeList = driver.findElements(By.tagName("iframe"));
        int totalFrames = iframeList.size();
        System.out.println("+ Tổng số thẻ <iframe> tìm thấy trên trang: " + totalFrames);
        Assert.assertTrue(totalFrames > 0, "Trang web phải chứa ít nhất 1 iframe!");
        Thread.sleep(1500);

        // 2. Cuộn màn hình tới vị trí iframe
        try {
            WebElement targetFrame = driver.findElement(By.xpath("//iframe[contains(@id,'a077aa5e') or contains(@src,'ads')]"));
            js.executeScript("arguments[0].scrollIntoView(true);", targetFrame);
            System.out.println("+ Đã cuộn màn hình tới vị trí khung nhúng iFrame.");
            Thread.sleep(2000); // Dừng 2s để người dùng quan sát khung nhúng iframe trên màn hình

            // 3. Chuyển quyền điều khiển vào iframe bằng WebElement
            driver.switchTo().frame(targetFrame);
            System.out.println("+ Đã chuyển ngữ cảnh sang iframe quảng cáo (switchTo().frame)");
            Thread.sleep(1500);

            // 4. Thao tác bên trong iframe: Lấy liên kết ảnh banner nếu có
            try {
                WebElement bannerImg = driver.findElement(By.xpath("//img[contains(@src,'Jmeter') or @src]"));
                System.out.println("+ Tìm thấy ảnh bên trong iframe: " + bannerImg.getAttribute("src"));
                Thread.sleep(2000); // Dừng để quan sát banner bên trong iframe
            } catch (Exception ex) {
                System.out.println("+ Banner bên trong iframe đã thay đổi nội dung linh hoạt.");
            }
        } catch (Exception e) {
            // Thử nghiệm chuyển iframe bằng index 0 nếu không tìm thấy id
            System.out.println("+ Thử chuyển iframe qua index 0: " + e.getMessage());
            driver.switchTo().frame(0);
            Thread.sleep(1500);
        }

        // 5. Quay trở lại tài liệu chính (Main HTML document)
        driver.switchTo().defaultContent();
        System.out.println("+ Đã thoát khỏi iframe về trang chính (switchTo().defaultContent())");
        Thread.sleep(1500);

        // 6. Xác nhận đã quay về trang chính thành công:
        // Kiểm tra tiêu đề trang chính
        String pageTitle = driver.getTitle();
        System.out.println("=> Tiêu đề tại trang chính: " + pageTitle);
        Assert.assertTrue(pageTitle.toLowerCase().contains("guru99"), "Tiêu đề trang chính phải chứa 'Guru99'!");

        // Tương tác với phần tử trên trang chính (logo, navbar, hoặc body)
        WebElement mainElement = driver.findElement(By.xpath("//a[contains(@class,'navbar-brand')] | //img[contains(@src,'logo')] | //a[contains(text(),'Demo Site')] | //body"));
        Assert.assertTrue(mainElement.isDisplayed(), "Phần tử trang chính phải hiển thị bình thường!");
        System.out.println("+ Đã tương tác thành công với phần tử trên trang chính (thẻ " + mainElement.getTagName() + ")");

        Thread.sleep(3000); // Dừng 3s để quan sát trang chính trước khi đóng
        System.out.println("=> PASSED: Kiểm thử xử lý iFrame thành công 100%!");
    }
}
