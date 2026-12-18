# BÀI THỰC HÀNH SỐ 5: KIỂM THỬ NÂNG CAO VỚI TESTNG & CHẠY NHIỀU TEST SUITE

Dự án này là bài thực hành số 5 trong học phần **Kiểm thử tự động (Automation Testing)**, tập trung vào hai nội dung cốt lõi của TestNG:
1. **Kiểm thử thứ tự ưu tiên (Priority Test)**: Điều phối thứ tự thực thi chính xác của các phương thức kiểm thử theo luồng nghiệp vụ liên tiếp.
2. **Chạy nhiều Test Suite độc lập (Run Multiple Test Suites)**: Phân chia các bài kiểm thử vào nhiều package khác nhau (`com.suite1`, `com.suite2`), cấu hình tập trung bằng file XML (`testng.xml`).

---

## 1. Cấu trúc thư mục dự án

```
Buoi_5/
├── pom.xml                                     # Cấu hình Maven (Selenium 4, TestNG, Surefire Plugin)
├── testng.xml                                  # Cấu hình Multi-Suite quản lý tất cả các Test & Packages
├── src/
│   ├── base/
│   │   └── BaseTest.java                       # BaseTest cho cấu hình chung
│   ├── lab1/
│   │   └── GooglePriorityTest.java             # Lab 1: Priority Test 4 bước theo đúng đề bài
│   ├── com/
│   │   ├── suite1/
│   │   │   └── Flipkart.java                   # Lab 2 Suite 1: Tìm kiếm & giỏ hàng Flipkart
│   │   └── suite2/
│   │       └── Snapdeal.java                   # Lab 2 Suite 2: Tìm kiếm & giỏ hàng Snapdeal
└── README.md                                   # Tài liệu hướng dẫn chi tiết
```

---

## 2. Chi tiết các bài thực hành (Labs)

### Lab 1: Priority Test Google Search (`GooglePriorityTest.java`)
Thực hiện kịch bản tìm kiếm Google với từ khóa `Facebook`, đảm bảo thứ tự thực thi chuẩn qua thuộc tính `priority`:
- **Method 1** (`priority = 1`): `openBrowser()` - Khởi tạo Chrome và mở cửa sổ.
- **Method 2** (`priority = 2`): `launchGoogle()` - Truy cập `https://www.google.com` và xác nhận tiêu đề ban đầu.
- **Method 3** (`priority = 3`): `performSearchAndClick1stLink()` - Nhập từ khóa `Facebook` vào thanh tìm kiếm, nhấn Enter và chờ kết quả.
- **Method 4** (`priority = 4`): `FaceBookPageTitleVerification()` - Kiểm tra tiêu đề trang kết quả có chứa từ khóa `Facebook`.

### Lab 2: Chạy nhiều Test Suites (`testng.xml`)
Dự án được phân chia thành 2 package riêng biệt đại diện cho 2 module/hệ thống thương mại điện tử:
1. **Package `com.suite1` - `Flipkart.java`**:
   - Truy cập `https://www.flipkart.com/`.
   - Tự động đóng popup đăng nhập.
   - Tìm kiếm sản phẩm (`Headphones`).
   - Điều hướng và kiểm tra trạng thái trang giỏ hàng (`/viewcart`).
2. **Package `com.suite2` - `Snapdeal.java`**:
   - Truy cập `https://www.snapdeal.com/`.
   - Tìm kiếm sản phẩm (`Watch`).
   - Mở và xác thực chức năng giỏ hàng (`/cart`).

---

## 3. Hướng dẫn chạy kiểm thử

### Trong Eclipse:
- Chuột phải vào file `testng.xml` $\rightarrow$ **Run As** $\rightarrow$ **TestNG Suite**.
- Hoặc chạy từng class riêng lẻ bằng **Run As** $\rightarrow$ **TestNG Test** hoặc **Java Application** (nhấn **Ctrl + F11**).

### Bằng Maven Command Line:
```powershell
# Biên dịch dự án:
mvn compile

# Chạy toàn bộ Multi-Suite cấu hình trong testng.xml:
mvn test
```
