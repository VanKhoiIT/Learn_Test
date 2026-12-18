package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DataReader;
import utils.ExcelUtils;

/**
 * ==============================================================================
 * CÂU I.1: KIỂM THỬ CHỨC NĂNG LOGIN ORANGEHRM LẤY DỮ LIỆU TỪ FILE EXCEL (.xls)
 * - Gồm 2 test case lấy từ data/login_data.xls:
 *   + Test case 1: Đăng nhập thành công (Admin / admin123)
 *   + Test case 2: Đăng nhập thất bại (Admin / sai_mat_khau_123)
 * - Tự động ghi kết quả Passed/Failed ngược lại vào file Excel (giống Tong_hop)
 * ==============================================================================
 */
public class LoginTest extends BaseTest {

    private static int xlsRowIndex = 1;

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String xlsPath = ConfigReader.getProperty("xls.path", "data/login_data.xls");
        String sheetName = ConfigReader.getProperty("xls.sheet", "LoginData");
        return DataReader.readLoginXls(xlsPath, sheetName);
    }

    @Test(priority = 1, dataProvider = "loginData", description = "Câu I.1: Kiểm thử Login OrangeHRM (1 thành công, 1 thất bại) lấy dữ liệu từ file Excel")
    public void testLoginFromFile(String username, String password, String expectedResult, String currentStatus) throws InterruptedException {
        String xlsPath = ConfigReader.getProperty("xls.path", "data/login_data.xls");
        String sheetName = ConfigReader.getProperty("xls.sheet", "LoginData");
        int currentRow = xlsRowIndex++;

        System.out.println(">>> [CÂU I.1 - LOGIN] Username: " + username + " | Expected: " + expectedResult);

        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.open(baseUrl);
            Thread.sleep(1500);

            loginPage.login(username, password);
            Thread.sleep(2000);

            if ("success".equalsIgnoreCase(expectedResult)) {
                Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"), "URL sau khi đăng nhập thành công phải chứa '/dashboard'!");
                Assert.assertTrue(loginPage.isLoggedIn(), "Profile người dùng phải hiển thị sau khi đăng nhập!");
                System.out.println("=> PASSED: Test case đăng nhập THÀNH CÔNG!");
            } else {
                String error = loginPage.getErrorMessage();
                System.out.println("+ Thông báo lỗi hiển thị: " + error);
                Assert.assertEquals(error, "Invalid credentials", "Thông báo lỗi phải là 'Invalid credentials'!");
                System.out.println("=> PASSED: Test case đăng nhập THẤT BẠI (bắt đúng thông báo lỗi)!");
            }

            ExcelUtils.setCellData(xlsPath, sheetName, currentRow, 3, "Passed");
            System.out.println("=> Đã ghi 'Passed' vào file " + xlsPath + " (dòng " + currentRow + ")");
        } catch (Throwable t) {
            ExcelUtils.setCellData(xlsPath, sheetName, currentRow, 3, "Failed");
            throw t;
        }
    }
}

