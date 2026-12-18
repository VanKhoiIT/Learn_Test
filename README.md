# HỆ THỐNG BÀI TẬP VÀ THỰC HÀNH: KIỂM THỬ TỰ ĐỘNG (AUTOMATION TESTING)

> **Học phần:** Kiểm thử tự động (Automation Testing)  
> **Chuyên ngành:** Công nghệ phần mềm  
> **Công nghệ & Thư viện cốt lõi:** Java (JDK 17+), Eclipse IDE, Apache Maven, Selenium WebDriver 4, TestNG, JUnit 5, WebDriverManager, Apache POI (`.xls` / `.xlsx`).

---

## 1. Cấu trúc thư mục gọn gàng

- [`RUN_MENU.bat`](file:///d:/MY%20STUDY/HK1_4/AutoTest/RUN_MENU.bat) — **File chạy tổng duy nhất ở thư mục gốc**, mở menu chọn nhanh từ `Buoi_1` đến `Buoi_10` và `Tong_hop`.
- `Buoi_1` $\rightarrow$ `Buoi_10` — 10 dự án Maven độc lập tương ứng từng buổi học (mỗi thư mục có sẵn `run_test_buoi*.bat` và các file chạy từng lab riêng bên trong).
- [`Tong_hop`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop) — **Dự án Giữa Kỳ / Tổng hợp** kiểm thử `https://automationexercise.com` theo chuẩn **POM + Data-Driven (`.csv` & `.xls`)**.
- [`Bai tap_Thuc hanh_Kiem thu tu dong.docx`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Bai%20tap_Thuc%20hanh_Kiem%20thu%20tu%20dong.docx) — Tài liệu đề bài gốc.

---

## 2. Bản đồ tổng quan các dự án thực hành

| Thư mục dự án | Tên bài thực hành | Chủ đề trọng tâm & Công nghệ | Trạng thái kiểm thử |
| :--- | :--- | :--- | :--- |
| [**`Buoi_1`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Buoi_1) | **Bài thực hành số 1** | Thuật toán Java & Kiểm thử đơn vị với **JUnit 5** (@Test, @RepeatedTest, @ParameterizedTest, @CsvSource, @CsvFileSource, @MethodSource). | ✅ **22/22 Tests PASSED** |
| [**`Buoi_2`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Buoi_2) | **Bài thực hành số 2** | Cài đặt môi trường **Selenium WebDriver** (ChromeDriver, WebDriverManager, Lab 1 Hello World, Lab 2 Google & OrangeHRM, DemoQA). | ✅ **BUILD SUCCESS & Run OK** |
| [**`Buoi_3`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Buoi_3) | **Bài thực hành số 3** | Hàm WebDriver, WebElement & Locators: Gộp Lab 1 & 2 OrangeHRM; Lab 3 DemoQA Text Box; Lab 4 YouTube Search & Facebook Login. | ✅ **4 Files Compiles OK** |
| [**`Buoi_4`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Buoi_4) | **Bài thực hành số 4** | Thao tác Checkbox, Radio, Dropdown (`Select` class) & Kiểm thử **TestNG** (`findElement`, `findElements`, Guru99, Newtours, OrangeHRM). | ✅ **BUILD SUCCESS & Run OK** |
| [**`Buoi_5`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Buoi_5) | **Bài thực hành số 5** | TestNG nâng cao: **Priority Test** (Google Search "Facebook") & **Multi-suite TestNG** (`com.suite1.Flipkart`, `com.suite2.Snapdeal`). | ✅ **BUILD SUCCESS & Run OK** |
| [**`Buoi_6`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Buoi_6) | **Bài thực hành số 6** | **Actions class** (Right/Double click, Drag & Drop, Shift), **Robot class** (Clipboard, mouseWheel), **Alert**, **Popup Window**, **iFrame**. | ✅ **BUILD SUCCESS & Run OK** |
| [**`Buoi_7`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Buoi_7) | **Bài thực hành số 7** | Mô hình **Page Object Model (POM)**: Base (`BaseTest`, `BasePage`), Pages (`LoginPage`, `DashboardPage`...), Tests & **Page Factory** (`@FindBy`). | ✅ **12 Files Compiles OK** |
| [**`Buoi_8`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Buoi_8) | **Bài thực hành số 8** | Kiểm thử toàn diện **OrangeHRM** ứng dụng **POM + Maven + TestNG Listener** (Login, Admin User, My Info, PIM). | ✅ **12 Files Compiles OK** |
| [**`Buoi_9`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Buoi_9) | **Bài thực hành số 9** | **Data-Driven Testing (DDT)** đọc & ghi kết quả vào Excel (`.xlsx`) bằng Apache POI và `config.properties`. | ✅ **9/9 Tests PASSED & Ghi Excel OK** |
| [**`Buoi_10`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Buoi_10) | **Bài thực hành số 10** | Dự án E2E: **Shopee**, **Facebook**, **OrangeHRM** + Tự động chụp màn hình khi Fail (`TestScreenshotListener`). | ✅ **3/3 Shopee Tests PASSED** |
| [**`Tong_hop`**](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop) | **Bài Giữa Kỳ** | Kiểm thử `automationexercise.com` chuẩn **POM**: Register/Login/Logout (`.csv` & `.xls`), All Products & Detail, Search Product. | ✅ **4/4 Tests PASSED** |

---

## 3. Hướng dẫn chạy nhanh

1. **Chạy qua Menu tổng (khuyên dùng):** Double-click file [`RUN_MENU.bat`](file:///d:/MY%20STUDY/HK1_4/AutoTest/RUN_MENU.bat) ở thư mục gốc và chọn số tương ứng (`1`–`11`).
2. **Chạy riêng từng bài:** Vào trực tiếp thư mục `Buoi_X` (hoặc `Tong_hop`) và double-click file `.bat` bên trong.
3. **Chạy trên Eclipse IDE:** Import từng thư mục dự án (`Existing Maven Projects`) $\rightarrow$ chuột phải file `testng.xml` $\rightarrow$ **Run As** $\rightarrow$ **TestNG Suite**.
