# BÀI THỰC HÀNH SỐ 2: CÀI ĐẶT & THIẾT LẬP MÔI TRƯỜNG SELENIUM WEBDRIVER

Dự án này là bài thực hành số 2 trong học phần **Kiểm thử tự động (Automation Testing)**, nhằm thiết lập môi trường hoàn chỉnh với JDK, Eclipse, Selenium WebDriver, Browser Driver (ChromeDriver/WebDriverManager) và chạy các kịch bản kiểm thử khởi đầu.

---

## 1. Cấu trúc thư mục dự án

```
Buoi_2/
├── pom.xml                               # File cấu hình Maven (Selenium 4, WebDriverManager, slf4j-simple)
├── HuongDan_Eclipse.md                   # Tài liệu hướng dẫn chi tiết về các tính năng của IDE Eclipse
├── src/
│   └── SeleniumTest/                     # Mã nguồn kiểm thử Selenium
│       ├── Lab1_HelloWorld.java          # Lab 1: Kiểm tra môi trường & In 'Hello World !'
│       ├── Lab2_InitBrowser.java         # Lab 2: Mở Chrome, Google -> OrangeHRM, in tiêu đề
│       ├── InitBrowser.java              # File gốc theo mẫu thực hành
│       └── Lab_BoSung_DemoQA.java        # Phần mở rộng: Điều hướng website DemoQA, lấy title/URL/source
└── README.md                             # Tài liệu tổng quan dự án
```

---

## 2. Chi tiết các bài thực hành (Labs)

### Lab 1: Kiểm tra môi trường (`Lab1_HelloWorld.java`)
- In ra console chuỗi `Hello World !`.
- Xuất chi tiết thông tin hệ thống: phiên bản Java, hệ điều hành, cấu hình người dùng để xác nhận môi trường sẵn sàng.

### Lab 2: Khởi tạo trình duyệt với Selenium WebDriver (`Lab2_InitBrowser.java` / `InitBrowser.java`)
- Sử dụng `WebDriverManager.chromedriver().setup()` để tự động hóa hoàn toàn việc tải và cài đặt ChromeDriver tương thích.
- Sử dụng `ChromeOptions` để loại trừ các lỗi kết nối nguồn gốc (`--remote-allow-origins=*`).
- Phóng to toàn màn hình (`driver.manage().window().maximize()`).
- Thiết lập thời gian chờ ngầm định (`implicitlyWait(Duration.ofSeconds(20))`).
- Mở trang `http://www.google.com`, sau đó điều hướng `navigate().to("https://opensource-demo.orangehrmlive.com/")`.
- Đọc tiêu đề trang web (`driver.getTitle()`) và in ra màn hình.
- Đóng trình duyệt dọn dẹp bộ nhớ (`driver.quit()`).

### Phần bổ sung & Mở rộng (`Lab_BoSung_DemoQA.java` & `HuongDan_Eclipse.md`)
- Tạo lớp mới điều hướng đến `https://demoqa.com/`.
- Kiểm tra tính hợp lệ của tiêu đề trang, địa chỉ URL và độ dài mã nguồn HTML.
- Tài liệu chuyên sâu `HuongDan_Eclipse.md` phân tích đầy đủ các góc nhìn, phím tắt (Ctrl+F11, Alt+F5, Ctrl+Space), và quy trình quản lý dự án Maven/TestNG trên Eclipse.

---

## 3. Hướng dẫn chạy chương trình

### Cách 1: Chạy bằng Eclipse IDE
1. Mở Eclipse, import dự án `Buoi_2`.
2. Chuột phải vào bất kỳ file Java nào trong package `SeleniumTest` (`Lab1_HelloWorld.java`, `Lab2_InitBrowser.java`, hoặc `Lab_BoSung_DemoQA.java`).
3. Chọn **Run As** $\rightarrow$ **Java Application** (hoặc nhấn **Ctrl + F11**).

### Cách 2: Chạy bằng Maven Command Line
```powershell
# Chạy Lab 1:
mvn exec:java -Dexec.mainClass="SeleniumTest.Lab1_HelloWorld"

# Chạy Lab 2 (Mở Google & OrangeHRM):
mvn exec:java -Dexec.mainClass="SeleniumTest.Lab2_InitBrowser"

# Chạy Phần mở rộng DemoQA:
mvn exec:java -Dexec.mainClass="SeleniumTest.Lab_BoSung_DemoQA"
```
