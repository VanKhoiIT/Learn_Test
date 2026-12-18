# BÀI THỰC HÀNH SỐ 8: KIỂM THỬ TOÀN DIỆN ORANGEHRM VỚI POM, MAVEN & TESTNG

Dự án này là bài thực hành số 8 trong học phần **Kiểm thử tự động (Automation Testing)**, xây dựng một bộ kiểm thử tự động hoàn chỉnh, chuyên nghiệp cho hệ thống quản trị nhân sự **OrangeHRM** (`https://opensource-demo.orangehrmlive.com/`) bằng sự kết hợp của:
1. **Kiến trúc Page Object Model (POM)**: Phân tách rõ ràng giữa cấu trúc trang và kịch bản test.
2. **Maven Build Tool**: Quản lý phụ thuộc và vòng đời kiểm thử tự động.
3. **TestNG & Custom Listener**: Điều phối kịch bản kiểm thử, ghi nhận thời gian thực thi và thống kê kết quả.

---

## 1. Cấu trúc thư mục dự án

```
Buoi_8/
├── pom.xml                                     # Cấu hình Maven (Selenium 4, TestNG, Surefire Plugin)
├── testng.xml                                  # File Suite cấu hình thực thi & tích hợp Listener
├── src/
│   ├── base/
│   │   ├── BaseTest.java                       # Quản lý WebDriver (@BeforeMethod, @AfterMethod)
│   │   └── BasePage.java                       # Các hàm dùng chung (click, sendKeys, getText, waitForVisibility)
│   ├── listeners/
│   │   └── CustomTestListener.java             # TestNG Listener ghi log thời gian & trạng thái Pass/Fail
│   ├── pages/
│   │   ├── LoginPage.java                      # Đóng gói form đăng nhập & các thông báo hợp lệ/lỗi
│   │   ├── DashboardPage.java                  # Đóng gói Dashboard & Menu điều hướng hệ thống
│   │   ├── AdminUserManagementPage.java        # Đóng gói tìm kiếm & lọc danh sách tài khoản Admin
│   │   ├── MyInfoPage.java                     # Đóng gói xem và cập nhật thông tin cá nhân
│   │   └── PimAddEmployeePage.java             # Đóng gói biểu mẫu thêm mới nhân viên PIM
│   └── tests/
│       ├── LoginFeaturesTest.java              # Test đăng nhập thành công, sai pass, bỏ trống trường
│       ├── AdminUserManagementTest.java        # Test tìm kiếm và quản lý user trong phân hệ Admin
│       ├── MyInfoUpdateTest.java               # Test xem và cập nhật thông tin cá nhân My Info
│       └── PimEmployeeTest.java                # Test tạo mới hồ sơ nhân viên trong phân hệ PIM
└── README.md                                   # Tài liệu hướng dẫn
```

---

## 2. Chi tiết các chức năng được kiểm thử

### 1. Phân hệ Đăng nhập (`LoginFeaturesTest.java`)
- `testValidLogin`: Đăng nhập với tài khoản hợp lệ `Admin` / `admin123`, xác nhận vào Dashboard và thực hiện Logout.
- `testInvalidPassword`: Đăng nhập sai mật khẩu, xác nhận thông báo lỗi `Invalid credentials`.
- `testEmptyCredentialsValidation`: Để trống cả hai trường username và password, xác nhận thông báo bắt buộc `Required`.

### 2. Phân hệ Quản trị User Admin (`AdminUserManagementTest.java`)
- Tìm kiếm tài khoản có Username là `Admin`.
- Xác nhận bảng dữ liệu phản hồi có ít nhất 1 dòng và cột Username chính xác là `Admin`.

### 3. Phân hệ Thông tin cá nhân (`MyInfoUpdateTest.java`)
- Truy cập vào mục **My Info**.
- Đọc thông tin họ và tên đầy đủ (`FullName`) và mã nhân viên (`Employee ID`).
- Cập nhật trường `Other Id` và nhấn `Save`.

### 4. Phân hệ Quản trị nhân sự PIM (`PimEmployeeTest.java`)
- Chuyển vào menu **PIM**, chọn tab **Add Employee**.
- Nhập thông tin nhân sự mới: First Name, Middle Name, Last Name.
- Nhấn Save và xác nhận mở ra trang Personal Details của nhân viên mới.

---

## 3. Hướng dẫn chạy kiểm thử

### Trong Eclipse:
- Chuột phải vào file `testng.xml` $\rightarrow$ **Run As** $\rightarrow$ **TestNG Suite**.
- Hoặc chuột phải vào từng file trong `src/tests/` $\rightarrow$ **Run As** $\rightarrow$ **TestNG Test** (hoặc **Ctrl + F11**).

### Bằng Maven Command Line:
```powershell
# Biên dịch dự án:
mvn compile

# Chạy toàn bộ Test Suite:
mvn test
```
