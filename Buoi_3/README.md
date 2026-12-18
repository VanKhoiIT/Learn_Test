# BÀI THỰC HÀNH SỐ 3: HÀM CỦA WEBDRIVER, WEBELEMENT & CÁC KỸ THUẬT ĐỊNH DANH (LOCATORS)

Bài thực hành số 3 trong học phần **Kiểm thử tự động (Automation Testing)**, tập trung vào việc làm chủ các hàm điều khiển trình duyệt của `WebDriver`, các tương tác với phần tử `WebElement` (`click`, `clear`, `sendKeys`, `getText`, `getAttribute`), và cách xác định vị trí phần tử qua `XPath`, `CSS Selector`, `id`, `name`.

---

## 1. Cấu trúc thư mục dự án

```
Buoi_3/
├── pom.xml                                     # Cấu hình Maven (Selenium 4, WebDriverManager)
├── run_test_buoi3.bat                          # File batch chạy kiểm thử nhanh với menu chọn Lab
├── src/
│   └── tests/                                  # Các bài kiểm thử theo đúng yêu cầu đề bài
│       ├── Lab1_Lab2_OrangeHRM.java            # Gộp Lab 1 & 2: Login -> Dashboard -> Maintenance -> My Info -> Logout
│       ├── Lab3_DemoQATextBox.java             # Lab 3: Điền biểu mẫu DemoQA Text Box thuần XPath
│       ├── Lab4_GoogleSearch.java              # Lab 4.1: Chức năng tìm kiếm Google & xác thực title
│       └── Lab4_FacebookLogin.java             # Lab 4.2: Chức năng đăng nhập Facebook
└── README.md                                   # Tài liệu hướng dẫn
```

---

## 2. Chi tiết các bài thực hành (Labs)

### Lab 1 & Lab 2: Kiểm thử toàn diện OrangeHRM (`Lab1_Lab2_OrangeHRM.java`)
Gộp trọn vẹn yêu cầu của cả Lab 1 và Lab 2 trong 1 luồng duy nhất:
1. Mở `www.google.com.vn`, sau đó dùng `driver.navigate().to()` sang OrangeHRM.
2. Đăng nhập với username: `Admin`, password: `admin123`.
3. Chờ Dashboard tải xong, lấy và in tiêu đề trang Dashboard (**Lab 1**).
4. Điều hướng vào menu **Maintenance**, xử lý form xác nhận mật khẩu Admin (**Lab 2**).
5. Điều hướng vào menu **My Info**, trích xuất và in ra:
   - Tiêu đề trang My Info.
   - Thông tin Personal Details: Họ và tên nhân viên (`Employee Full Name`), Mã nhân viên (`Employee Id`) (**Lab 2**).
6. Mở menu User Dropdown, bấm **Logout** và xác nhận quay về trang Login (**Lab 1**).
7. Đóng trình duyệt.

### Lab 3: Thao tác biểu mẫu DemoQA sử dụng XPath (`Lab3_DemoQATextBox.java`)
- Mở `https://demoqa.com/`, phóng to màn hình.
- Sử dụng 100% cú pháp XPath để định danh và tương tác:
  - Thẻ card Elements: `//h5[normalize-space()='Elements']/ancestor::div[contains(@class,'card')]`
  - Menu Text Box: `//li[contains(@class,'btn')]//span[text()='Text Box']`
  - Các ô nhập dữ liệu: `//input[@id='userName']`, `//input[@id='userEmail']`, `//textarea[@id='currentAddress']`, `//textarea[@id='permanentAddress']`.
  - Nút Submit: `//button[@id='submit']`.
- Trích xuất toàn bộ khối thông tin hiển thị tại vùng output bên dưới.

### Lab 4: Google Search & Facebook Login
- `Lab4_GoogleSearch.java`: Tự động nhập từ khóa, nhấn Enter, chờ kết quả, xác thực tiêu đề trang.
- `Lab4_FacebookLogin.java`: Tự động nhập email/password, nhấn nút Login và ghi nhận phản hồi hệ thống.

---

## 3. Hướng dẫn chạy kiểm thử

### Cách 1: Chạy bằng file Batch
Nhấp đúp chuột vào file **`run_test_buoi3.bat`** và chọn bài lab muốn chạy.

### Cách 2: Chạy bằng dòng lệnh Maven
```powershell
# Chạy Lab 1 & 2 (OrangeHRM toàn diện):
mvn exec:java -Dexec.mainClass="tests.Lab1_Lab2_OrangeHRM"

# Chạy Lab 3 (DemoQA Text Box bằng XPath):
mvn exec:java -Dexec.mainClass="tests.Lab3_DemoQATextBox"

# Chạy Lab 4.1 (Google Search):
mvn exec:java -Dexec.mainClass="tests.Lab4_GoogleSearch"

# Chạy Lab 4.2 (Facebook Login):
mvn exec:java -Dexec.mainClass="tests.Lab4_FacebookLogin"
```
