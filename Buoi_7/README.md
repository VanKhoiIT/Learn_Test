# BÀI THỰC HÀNH SỐ 7: THIẾT KẾ DỰ ÁN KIỂM THỬ THEO MÔ HÌNH TRANG (PAGE OBJECT MODEL - POM)

Dự án này là bài thực hành số 7 trong học phần **Kiểm thử tự động (Automation Testing)**, tái cấu trúc toàn diện mã nguồn các bài kiểm thử từ Buổi 2 đến Buổi 6 sang kiến trúc chuẩn công nghiệp **Page Object Model (POM)**.

---

## 1. Kiến trúc Page Object Model (POM)

Mô hình POM tách biệt hoàn toàn giữa:
1. **Lớp Đối tượng Trang (Page Objects)**: Chứa các định danh thuộc tính (Locators) và phương thức nghiệp vụ (Actions), không chứa Assert.
2. **Lớp Kiểm thử (Test Cases)**: Kế thừa `BaseTest`, khởi tạo các Page Object, gọi hành động và thực hiện xác thực kết quả (`Assert`).

```
Buoi_7/
├── pom.xml                                     # Cấu hình Maven
├── testng.xml                                  # Test Suite thực thi các ca kiểm thử POM
├── src/
│   ├── base/
│   │   ├── BaseTest.java                       # Quản lý WebDriver với TestNG @BeforeMethod, @AfterMethod
│   │   └── BasePage.java                       # Đóng gói Explicit Wait, click, sendKeys, jsClick
│   ├── pages/                                  # Tầng Page Objects
│   │   ├── LoginPage.java                      # OrangeHRM Login Page Object
│   │   ├── DashboardPage.java                  # OrangeHRM Dashboard & Side Menu Page Object
│   │   ├── MaintenancePage.java                # OrangeHRM Maintenance Password Confirm
│   │   ├── MyInfoPage.java                     # OrangeHRM Personal Details Page Object
│   │   ├── TextBoxPage.java                    # DemoQA Text Box Page Object
│   │   └── LoginPageFactory.java               # Mở rộng: Triển khai theo Page Factory (@FindBy)
│   └── tests/                                  # Tầng Test Cases
│       ├── LoginTest.java                      # Kiểm thử đăng nhập hợp lệ & sai mật khẩu
│       ├── DashboardNavigationTest.java        # Kiểm thử điều hướng menu & trích xuất My Info
│       ├── DemoQATextBoxPOMTest.java           # Kiểm thử form DemoQA Text Box thuần POM
│       └── PageFactoryTest.java                # Kiểm thử mở rộng với Page Factory
└── README.md                                   # Tài liệu hướng dẫn
```

---

## 2. Lợi ích vượt trội của POM

- **Dễ bảo trì (High Maintainability)**: Khi giao diện website thay đổi (ví dụ thay đổi id hoặc XPath của nút Login), chỉ cần sửa tại 1 dòng duy nhất trong `LoginPage.java`, không ảnh hưởng đến bất kỳ file test nào.
- **Tái sử dụng cao (Reusability)**: Phương thức `login("user", "pass")` có thể được tái sử dụng trong hàng trăm test case khác nhau.
- **Mã nguồn sạch (Clean & Readable Code)**: File test ngắn gọn, chỉ bao gồm các bước nghiệp vụ dễ đọc như `loginPage.login(...)` và `Assert.assertTrue(...)`.

---

## 3. Hướng dẫn chạy kiểm thử

### Trong Eclipse:
- Chuột phải vào `testng.xml` $\rightarrow$ **Run As** $\rightarrow$ **TestNG Suite**.
- Hoặc chạy từng file test trong package `tests` bằng **Run As** $\rightarrow$ **TestNG Test** (hoặc **Ctrl + F11**).

### Bằng Maven Command Line:
```powershell
# Biên dịch dự án:
mvn compile

# Chạy toàn bộ kiểm thử POM:
mvn test
```
