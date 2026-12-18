package tests;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 4 - LAB 3
 * Yêu cầu đề bài:
 * - Thử nghiệm cách xử lý Radio, Checkbox và Dropdown (Select class) trên các
 * website:
 * 1. https://demo.guru99.com/test/radio.html
 * 2. https://demo.guru99.com/test/newtours/register.php
 * 3. https://demo.guru99.com/test/facebook.html
 * ==============================================================================
 */
public class Lab3_RadioCheckboxDropdown extends BaseTest {

    /**
     * Test case 1: Thao tác Radio button và Checkbox trên Guru99 Radio Demo
     */
    @Test(priority = 1)
    public void testRadioAndCheckboxGuru99() throws InterruptedException {
        System.out.println(">>> [BÀI 4 - LAB 3.1] Kiểm thử Radio button & Checkbox...");
        driver.get("https://demo.guru99.com/test/radio.html");

        // 1. Thao tác Radio button: Chọn Option 1
        WebElement radio1 = driver.findElement(By.id("vfb-7-1"));
        WebElement radio2 = driver.findElement(By.id("vfb-7-2"));
        WebElement radio3 = driver.findElement(By.id("vfb-7-3"));

        radio1.click();
        System.out.println("+ Radio 1 được click. isSelected: " + radio1.isSelected());
        Assert.assertTrue(radio1.isSelected());

        // Chọn Radio 2 -> Radio 1 phải tự động bỏ chọn
        radio2.click();
        System.out.println("+ Radio 2 được click. isSelected: " + radio2.isSelected());
        Assert.assertTrue(radio2.isSelected());
        Assert.assertFalse(radio1.isSelected(), "Khi chọn Radio 2 thì Radio 1 phải uncheck!");

        // 2. Thao tác Checkbox: Chọn Checkbox 1 và Checkbox 3
        WebElement chk1 = driver.findElement(By.id("vfb-6-0"));
        WebElement chk2 = driver.findElement(By.id("vfb-6-1"));
        WebElement chk3 = driver.findElement(By.id("vfb-6-2"));

        if (!chk1.isSelected())
            chk1.click();
        if (!chk3.isSelected())
            chk3.click();

        System.out.println("+ Checkbox 1 isSelected: " + chk1.isSelected());
        System.out.println("+ Checkbox 2 isSelected: " + chk2.isSelected());
        System.out.println("+ Checkbox 3 isSelected: " + chk3.isSelected());

        Assert.assertTrue(chk1.isSelected());
        Assert.assertFalse(chk2.isSelected());
        Assert.assertTrue(chk3.isSelected());

        // Bỏ chọn (Uncheck) Checkbox 1
        chk1.click();
        System.out.println("+ Sau khi click lần 2, Checkbox 1 isSelected: " + chk1.isSelected());
        Assert.assertFalse(chk1.isSelected());

        Thread.sleep(1000);
    }

    /**
     * Test case 2: Thao tác Dropdown đơn (Single Select) bằng Select class trên
     * Newtours
     */
    @Test(priority = 2)
    public void testDropdownNewtours() throws InterruptedException {
        System.out.println(">>> [BÀI 4 - LAB 3.2] Kiểm thử Dropdown với Select class...");
        driver.get("https://demo.guru99.com/test/newtours/register.php");

        // Tìm thẻ <select name="country">
        WebElement countryDropdown = driver.findElement(By.name("country"));
        Select selectCountry = new Select(countryDropdown);

        // 1. Kiểm tra Dropdown có hỗ trợ đa chọn (multiple) không
        System.out.println("+ Is multiple select: " + selectCountry.isMultiple());
        Assert.assertFalse(selectCountry.isMultiple(), "Dropdown quốc gia là đơn chọn");

        // 2. In tổng số quốc gia trong dropdown
        List<WebElement> options = selectCountry.getOptions();
        System.out.println("+ Tổng số quốc gia trong danh sách: " + options.size());

        // 3. Chọn bằng Visible Text ("VIETNAM")
        selectCountry.selectByVisibleText("VIETNAM");
        WebElement selectedOption = selectCountry.getFirstSelectedOption();
        System.out.println("=> Quốc gia được chọn (Visible Text): " + selectedOption.getText());
        Assert.assertEquals(selectedOption.getText().trim(), "VIETNAM");

        // 4. Chọn bằng Value ("UNITED STATES")
        selectCountry.selectByValue("UNITED STATES");
        System.out.println("=> Quốc gia được chọn (Value): " + selectCountry.getFirstSelectedOption().getText());
        Assert.assertEquals(selectCountry.getFirstSelectedOption().getText().trim(), "UNITED STATES");

        // 5. Chọn bằng Index (Index 10)
        selectCountry.selectByIndex(10);
        System.out.println("=> Quốc gia được chọn (Index 10): " + selectCountry.getFirstSelectedOption().getText());

        Thread.sleep(1000);
    }

    /**
     * Test case 3: Thao tác cụm Dropdown Ngày/Tháng/Năm trên Facebook Demo
     */
    // @Test(priority = 3)
    // public void testFacebookBirthdayDropdown() throws InterruptedException {
    // System.out.println(">>> [BÀI 4 - LAB 3.3] Kiểm thử Dropdowns
    // Ngày/Tháng/Năm...");
    // driver.get("https://demo.guru99.com/test/facebook.html");

    // try {
    // // Dropdown Tháng
    // Select selMonth = new Select(driver.findElement(By.id("month")));
    // selMonth.selectByVisibleText("Nov");
    // System.out.println("+ Chọn Tháng: " +
    // selMonth.getFirstSelectedOption().getText());

    // // Dropdown Ngày
    // Select selDay = new Select(driver.findElement(By.id("day")));
    // selDay.selectByValue("25");
    // System.out.println("+ Chọn Ngày: " +
    // selDay.getFirstSelectedOption().getText());

    // // Dropdown Năm
    // Select selYear = new Select(driver.findElement(By.id("year")));
    // selYear.selectByVisibleText("2002");
    // System.out.println("+ Chọn Năm: " +
    // selYear.getFirstSelectedOption().getText());

    // Assert.assertEquals(selMonth.getFirstSelectedOption().getText(), "Nov");
    // Assert.assertEquals(selDay.getFirstSelectedOption().getText(), "25");
    // Assert.assertEquals(selYear.getFirstSelectedOption().getText(), "2002");
    // } catch (Exception ex) {
    // System.out.println("+ Bỏ qua nếu cấu trúc trang demo thay đổi: " +
    // ex.getMessage());
    // }

    // Thread.sleep(1000);
    // }
    //
    // Cho phép chạy trực tiếp từ Eclipse
    public static void main(String[] args) {
        Lab3_RadioCheckboxDropdown runner = new Lab3_RadioCheckboxDropdown();
        runner.setUp();
        try {
            runner.testRadioAndCheckboxGuru99();
            runner.testDropdownNewtours();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            runner.tearDown();
        }
    }
}
