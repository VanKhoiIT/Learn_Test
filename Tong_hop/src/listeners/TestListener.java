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
 * TÍCH HỢP BUỔI 8 + BUỔI 10 - TESTNG LISTENER (LOG BÁO CÁO + CHỤP ẢNH KHI FAIL)
 * - Buổi 8 (CustomTestListener): In log đầu/cuối Suite, tính thời gian chạy
 * (ms)
 * - Buổi 10 (TestScreenshotListener): Tự động chụp ảnh lưu vào screenshots/ khi
 * Fail
 * ==============================================================================
 */
public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("==========================================================");
        System.out.println(" [TEST SUITE START] Bắt đầu chạy Suite: " + context.getName());
        System.out.println("==========================================================");
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println(">>> [START TEST]: " + result.getMethod().getMethodName()
                + " - " + result.getMethod().getDescription());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        long duration = result.getEndMillis() - result.getStartMillis();
        System.out.println(">>> [TEST PASSED]: " + result.getMethod().getMethodName()
                + " (" + duration + " ms)");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.err.println(">>> [TEST FAILED]: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            System.err.println("    Nguyên nhân: " + result.getThrowable().getMessage());
        }

        Object currentClass = result.getInstance();
        if (currentClass instanceof BaseTest) {
            WebDriver driver = ((BaseTest) currentClass).getDriver();
            if (driver != null) {
                try {
                    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                    File dest = new File("screenshots/" + result.getName() + "_" + timestamp + ".png");
                    dest.getParentFile().mkdirs();
                    FileUtils.copyFile(src, dest);
                    System.err.println("=> [Screenshot Saved]: " + dest.getAbsolutePath());
                } catch (IOException e) {
                    System.err.println("Không thể lưu ảnh chụp màn hình: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println(">>> [TEST SKIPPED]: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("==========================================================");
        System.out.println(" [TEST SUITE FINISH] Hoàn tất Suite: " + context.getName());
        System.out.println(" Passed : " + context.getPassedTests().size());
        System.out.println(" Failed : " + context.getFailedTests().size());
        System.out.println(" Skipped: " + context.getSkippedTests().size());
        System.out.println("==========================================================");
    }
}
