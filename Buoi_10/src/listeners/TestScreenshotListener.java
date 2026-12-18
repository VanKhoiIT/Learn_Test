package listeners;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import base.BaseTest;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 10 - PHẦN MỞ RỘNG: TESTNG SCREENSHOT LISTENER
 * Tự động chụp ảnh màn hình khi ca kiểm thử thất bại và lưu vào thư mục screenshots/
 * ==============================================================================
 */
public class TestScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        System.err.println(">>> [FAIL DETECTED]: " + result.getName() + " thất bại. Tiến hành chụp ảnh màn hình...");
        
        Object currentClass = result.getInstance();
        if (currentClass instanceof BaseTest) {
            WebDriver driver = ((BaseTest) currentClass).getDriver();
            if (driver != null) {
                try {
                    TakesScreenshot ts = (TakesScreenshot) driver;
                    File src = ts.getScreenshotAs(OutputType.FILE);
                    
                    String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                    String destPath = "screenshots/" + result.getName() + "_" + timestamp + ".png";
                    
                    File dest = new File(destPath);
                    dest.getParentFile().mkdirs();
                    FileUtils.copyFile(src, dest);
                    System.out.println("=> [Screenshot Saved]: " + dest.getAbsolutePath());
                } catch (IOException e) {
                    System.err.println("Không thể chụp ảnh màn hình: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println(">>> [TEST PASSED]: " + result.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println(">>> [RUNNING TEST]: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("=== [BẮT ĐẦU SUITE BÀI 10]: " + context.getName() + " ===");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("=== [HOÀN TẤT SUITE BÀI 10]: " + context.getName() + " ===");
    }
}
