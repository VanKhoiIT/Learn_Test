package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;
import pages.LoginSignupPage;
import pages.SignupFormPage;
import utils.ConfigReader;
import utils.DataReader;
import utils.ExcelUtils;

public class AuthTest extends BaseTest {

    private static int xlsRowIndex = 1;

    @DataProvider(name = "csvUserData")
    public Object[][] getCsvUserData() {
        String csvPath = ConfigReader.getProperty("csv.path", "data/users.csv");
        return DataReader.readCsv(csvPath);
    }

    @DataProvider(name = "xlsUserData")
    public Object[][] getXlsUserData() {
        String xlsPath = ConfigReader.getProperty("xls.path", "data/users.xls");
        String sheetName = ConfigReader.getProperty("xls.sheet", "Users");
        return DataReader.readXls(xlsPath, sheetName);
    }

    @Test(priority = 1, dataProvider = "csvUserData", description = "Register -> Logout -> Login với dữ liệu từ file CSV")
    public void testRegisterLogoutLoginFromCSV(
            String name, String email, String password, String day, String month, String year,
            String firstName, String lastName, String company, String address,
            String country, String state, String city, String zipcode, String mobile) throws InterruptedException {
        System.out.println(">>> [TEST 1A - CSV] Chạy kịch bản Register / Logout / Login từ CSV...");
        runFullAuthFlow(name, email, password, day, month, year,
                firstName, lastName, company, address, country, state, city, zipcode, mobile);
    }

    @Test(priority = 2, dataProvider = "xlsUserData", description = "Register -> Logout -> Login từ Excel (.xls) và ghi kết quả ngược lại Excel")
    public void testRegisterLogoutLoginFromXLS(
            String name, String email, String password, String day, String month, String year,
            String firstName, String lastName, String company, String address,
            String country, String state, String city, String zipcode, String mobile, String currentStatus)
            throws InterruptedException {
        System.out.println(">>> [TEST 1B - XLS] Chạy kịch bản Register / Logout / Login từ Excel (.xls)...");
        String xlsPath = ConfigReader.getProperty("xls.path", "data/users.xls");
        String sheetName = ConfigReader.getProperty("xls.sheet", "Users");
        int currentRow = xlsRowIndex++;

        try {
            runFullAuthFlow(name, email, password, day, month, year,
                    firstName, lastName, company, address, country, state, city, zipcode, mobile);
            // Ghi kết quả Passed vào cột 15 (cột 'status') trong file Excel giống Buổi 9
            ExcelUtils.setCellData(xlsPath, sheetName, currentRow, 15, "Passed");
            System.out.println("=> Đã ghi 'Passed' vào file " + xlsPath + " (dòng " + currentRow + ")");
        } catch (Throwable t) {
            ExcelUtils.setCellData(xlsPath, sheetName, currentRow, 15, "Failed");
            System.err.println("=> Đã ghi 'Failed' (màu đỏ) vào file " + xlsPath + " (dòng " + currentRow + ")");
            throw t;
        }
    }

    @Test(priority = 3, description = "Negative Test (Buổi 8): Đăng nhập với email/mật khẩu sai")
    public void testLoginInvalidCredentials() throws InterruptedException {
        System.out.println(">>> [TEST 1C - NEGATIVE] Kiểm thử đăng nhập sai thông tin...");
        HomePage homePage = new HomePage(driver);
        LoginSignupPage loginSignupPage = new LoginSignupPage(driver);

        homePage.open(baseUrl);
        homePage.clickSignupLogin();
        Assert.assertTrue(loginSignupPage.isLoginHeadingVisible(), "Phải hiển thị form Login!");

        loginSignupPage.enterLoginInfo("khong_ton_tai_999@example.com", "MatKhauSai123");
        loginSignupPage.clickLoginButton();
        Thread.sleep(1500);

        String error = loginSignupPage.getLoginErrorMessage();
        System.out.println("=> Thông báo lỗi hiển thị: " + error);
        Assert.assertEquals(error, "Your email or password is incorrect!");
        System.out.println("=> PASSED: Đã bắt đúng thông báo lỗi khi đăng nhập sai!");
    }

    private void runFullAuthFlow(
            String name, String rawEmail, String password, String day, String month, String year,
            String firstName, String lastName, String company, String address,
            String country, String state, String city, String zipcode, String mobile) throws InterruptedException {

        String uniqueEmail = rawEmail.contains("@")
                ? rawEmail.split("@")[0] + "_" + System.currentTimeMillis() + "@" + rawEmail.split("@")[1]
                : rawEmail;

        HomePage homePage = new HomePage(driver);
        LoginSignupPage loginSignupPage = new LoginSignupPage(driver);
        SignupFormPage signupFormPage = new SignupFormPage(driver);

        // 1. Mở trang chủ và xác minh
        homePage.open(baseUrl);
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Trang chủ phải hiển thị!");
        Thread.sleep(1000);

        // 2. Vào trang Signup / Login và đăng ký tài khoản mới
        homePage.clickSignupLogin();
        Assert.assertTrue(loginSignupPage.isNewUserSignupVisible(), "'New User Signup!' phải hiển thị!");

        loginSignupPage.enterSignupInfo(name, uniqueEmail);
        System.out.println("+ Đăng ký với Name: " + name + " | Email: " + uniqueEmail);
        Thread.sleep(1000);
        loginSignupPage.clickSignupButton();

        // 3. Điền đầy đủ thông tin tài khoản
        Assert.assertTrue(signupFormPage.isEnterAccountInfoVisible(), "'ENTER ACCOUNT INFORMATION' phải hiển thị!");
        signupFormPage.fillAccountInformation(
                password, day, month, year,
                firstName, lastName, company, address,
                country, state, city, zipcode, mobile);
        Thread.sleep(1000);
        signupFormPage.clickCreateAccount();

        // 4. Xác minh tạo tài khoản thành công
        Assert.assertTrue(signupFormPage.isAccountCreatedVisible(), "'ACCOUNT CREATED!' phải hiển thị!");
        System.out.println("+ Tạo tài khoản thành công (ACCOUNT CREATED!)");
        Thread.sleep(1500);
        signupFormPage.clickContinue();

        // 5. Xác minh đã tự động đăng nhập
        Assert.assertTrue(homePage.isLoggedInAsDisplayed(), "'Logged in as username' phải hiển thị!");
        Assert.assertTrue(homePage.getLoggedInAsText().contains(name), "Tên đăng nhập phải chứa: " + name);
        System.out.println("+ Trạng thái sau đăng ký: " + homePage.getLoggedInAsText());
        Thread.sleep(1500);

        // 6. Thực hiện LOGOUT
        homePage.clickLogout();
        Assert.assertTrue(loginSignupPage.isLoginHeadingVisible(), "Sau khi Logout phải quay lại trang Login!");
        System.out.println("+ Đã Logout thành công!");
        Thread.sleep(1500);

        // 7. Thực hiện LOGIN lại với tài khoản vừa đăng ký
        loginSignupPage.enterLoginInfo(uniqueEmail, password);
        Thread.sleep(1000);
        loginSignupPage.clickLoginButton();

        Assert.assertTrue(homePage.isLoggedInAsDisplayed(), "Đăng nhập lại phải thành công!");
        Assert.assertTrue(homePage.getLoggedInAsText().contains(name), "Tên người dùng sau Login phải khớp!");
        System.out.println("+ Đã Login lại thành công: " + homePage.getLoggedInAsText());
        Thread.sleep(1500);

        // 8. Dọn dẹp: Xóa tài khoản test (E2E giống Buổi 10)
        homePage.deleteAccount();
        Assert.assertTrue(homePage.isAccountDeletedDisplayed(), "'ACCOUNT DELETED!' phải hiển thị!");
        System.out.println("+ Đã dọn dẹp tài khoản test (ACCOUNT DELETED!)");
        Thread.sleep(1000);
        homePage.clickContinueAfterDelete();

        System.out.println("=> PASSED: Hoàn thành đầy đủ chu trình Register -> Logout -> Login!");
    }
}
