package tests;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 4 - LAB 2
 * Yêu cầu đề bài:
 * - Dùng hàm findElements để thực hiện thao tác sau:
 *   + Điều hướng đến trang http://demo.guru99.com/test/ajax.html
 *   + In ra số lượng và giá trị text / value của tất cả các option radio
 * ==============================================================================
 */
public class Lab2_FindElementsRadioList extends BaseTest {

    @Test
    public void testFindElementsRadioList() {
        System.out.println(">>> [BÀI 4 - LAB 2] Bắt đầu duyệt danh sách bằng findElements...");

        String url = "https://demo.guru99.com/test/ajax.html";
        driver.get(url);
        System.out.println("+ Đã truy cập: " + url);

        // Sử dụng findElements để lấy toàn bộ các radio button có name='name'
        List<WebElement> elements = driver.findElements(By.name("name"));
        System.out.println("----------------------------------------------------------");
        System.out.println("Number of elements: " + elements.size());
        System.out.println("----------------------------------------------------------");

        Assert.assertTrue(elements.size() >= 2, "Số lượng radio button tìm thấy phải >= 2");

        // Duyệt từng element và in ra thuộc tính value
        for (int i = 0; i < elements.size(); i++) {
            WebElement radio = elements.get(i);
            String val = radio.getAttribute("value");
            String id = radio.getAttribute("id");
            boolean isChecked = radio.isSelected();
            System.out.println("Element [" + i + "] -> ID: " + id + " | Value: " + val + " | Checked: " + isChecked);
        }

        System.out.println(">>> [BÀI 4 - LAB 2] Hoàn thành Lab 2!");
    }

    // Cho phép chạy độc lập trong Eclipse
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/ajax.html");

        List<WebElement> elements = driver.findElements(By.name("name"));
        System.out.println("Number of elements: " + elements.size());
        for (int i = 0; i < elements.size(); i++) {
            System.out.println("Radio button text: " + elements.get(i).getAttribute("value"));
        }
        driver.quit();
    }
}
