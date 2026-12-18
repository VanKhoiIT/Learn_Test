package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 8 - PHẦN MỞ RỘNG: TESTNG LISTENER (BÁO CÁO & GHI LOG)
 * Lớp CustomTestListener lắng nghe các sự kiện kiểm thử và in thông tin chi tiết
 * ==============================================================================
 */
public class CustomTestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("==========================================================");
        System.out.println(" [TEST SUITE START] Bắt đầu thực thi Suite: " + context.getName());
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
                + " (Thời gian thực thi: " + duration + " ms)");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.err.println(">>> [TEST FAILED]: " + result.getMethod().getMethodName());
        System.err.println("   Lỗi chi tiết: " + result.getThrowable().getMessage());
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
