package tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 3 - GỘP LAB 1 & LAB 2 (ORANGEHRM)
 * Thỏa mãn toàn bộ yêu cầu của Lab 1 và Lab 2 trong cùng 1 bài test:
 * 1. Mở trang Google VN và điều hướng (navigate) sang OrangeHRM
 * 2. Đăng nhập với username: Admin, password: admin123
 * 3. [Lab 1] In ra tiêu đề của trang Dashboard
 * 4. [Lab 2] Confirm tài khoản để truy cập vào mục Maintenance
 * 5. [Lab 2] Chuyển sang mục My Info và in ra console:
 *    - Tiêu đề của trang hiện tại
 *    - Thông tin Personal Details: Employee Full Name, Employee Id
 * 6. [Lab 1] Thực hiện Đăng xuất (Logout) và kiểm tra quay về trang Login
 * 7. Đóng trình duyệt
 * ==============================================================================
 */
public class Lab1_Lab2_OrangeHRM {

    public static void main(String[] args) throws InterruptedException {
        System.out.println(">>> [BÀI 3 - LAB 1 & LAB 2] Bắt đầu kiểm thử toàn diện OrangeHRM...");

        // Khởi tạo ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Bước 1: [Lab 2] Mở Google, sau đó Navigate đến OrangeHRM
        System.out.println("+ 1. Mở trang Google VN và điều hướng sang OrangeHRM...");
        driver.get("https://www.google.com.vn");
        Thread.sleep(1000);

        String orangeHrmUrl = "https://opensource-demo.orangehrmlive.com/";
        driver.navigate().to(orangeHrmUrl);

        // Bước 2: Đăng nhập tài khoản
        System.out.println("+ 2. Đăng nhập với tài khoản Admin / admin123...");
        WebElement usernameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        usernameInput.clear();
        usernameInput.sendKeys("Admin");

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.clear();
        passwordInput.sendKeys("admin123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();
        System.out.println("+ Đã bấm nút Đăng nhập");

        // Bước 3: [Lab 1] Xác nhận vào Dashboard và in tiêu đề trang
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        String dashboardTitle = driver.getTitle();
        System.out.println("----------------------------------------------------------");
        System.out.println("=> [LAB 1] Tiêu đề trang Dashboard: " + dashboardTitle);
        System.out.println("----------------------------------------------------------");
        Thread.sleep(1500);

        // Bước 4: [Lab 2] Truy cập mục Maintenance & Confirm mật khẩu
        System.out.println("+ 3. [LAB 2] Chuyển sang menu 'Maintenance'...");
        WebElement maintenanceMenu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Maintenance' or normalize-space()='Maintenance']")));
        maintenanceMenu.click();
        Thread.sleep(1500);

        try {
            WebElement confirmPassInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@type='password' and @name='password']")));
            confirmPassInput.sendKeys("admin123");
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            System.out.println("   -> Đã xác nhận mật khẩu cho mục Maintenance.");
            Thread.sleep(1500);
        } catch (Exception e) {
            System.out.println("   -> Không yêu cầu xác nhận mật khẩu lại.");
        }

        // Bước 5: [Lab 2] Chuyển sang menu My Info & In thông tin cá nhân
        System.out.println("+ 4. [LAB 2] Chuyển sang menu 'My Info'...");
        WebElement myInfoMenu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='My Info' or normalize-space()='My Info']")));
        myInfoMenu.click();
        Thread.sleep(2000);

        System.out.println("----------------------------------------------------------");
        System.out.println("=> [LAB 2] Tiêu đề trang hiện tại (My Info): " + driver.getTitle());

        // Lấy Full Name và Employee Id
        try {
            WebElement firstNameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@name='firstName']")));
            WebElement lastNameInput = driver.findElement(By.xpath("//input[@name='lastName']"));
            String fullName = firstNameInput.getAttribute("value") + " " + lastNameInput.getAttribute("value");

            WebElement empIdInput = driver.findElement(
                    By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div//input"));
            String employeeId = empIdInput.getAttribute("value");

            System.out.println("=> [LAB 2] THÔNG TIN PERSONAL DETAILS:");
            System.out.println("   + Employee Full Name : " + fullName.trim());
            System.out.println("   + Employee Id        : " + employeeId);
        } catch (Exception e) {
            System.out.println("   -> Lỗi khi lấy thông tin Personal Details: " + e.getMessage());
        }
        System.out.println("----------------------------------------------------------");
        Thread.sleep(1500);

        // Bước 6: [Lab 1] Thực hiện Đăng xuất (Logout)
        System.out.println("+ 5. [LAB 1] Thực hiện Đăng xuất (Logout)...");
        WebElement userDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@class='oxd-userdropdown-tab']")));
        userDropdown.click();
        Thread.sleep(1000);

        WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Logout']")));
        logoutLink.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        System.out.println("=> [LAB 1] XÁC NHẬN: Logout thành công, đã quay về trang Login!");
        Thread.sleep(1500);

        // Bước 7: Đóng trình duyệt
        driver.quit();
        System.out.println("+ Đã đóng trình duyệt.");
        System.out.println(">>> [BÀI 3 - LAB 1 & LAB 2] Hoàn thành toàn bộ kịch bản!");
    }
}

