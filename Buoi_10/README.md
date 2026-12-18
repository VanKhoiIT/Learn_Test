# BÀI THỰC HÀNH SỐ 10: DỰ ÁN KIỂM THỬ TỰ ĐỘNG TOÀN DIỆN CHO CÁC WEBSITE THỰC TẾ

Dự án này là bài thực hành số 10 trong học phần **Kiểm thử tự động (Automation Testing)**, xây dựng dự án kiểm thử tự động toàn diện theo chuẩn mô hình POM, Maven, TestNG cho 3 hệ sinh thái web lớn:
1. **Shopee Việt Nam**: Kiểm thử chuyên sâu chức năng **Thêm vào giỏ hàng (Add to Cart)** với 3 test cases.
2. **Facebook**: Kiểm thử chức năng **Tạo tài khoản mới và xác nhận biểu mẫu đăng ký**.
3. **OrangeHRM**: Kiểm thử chu trình nhân sự **End-to-End (E2E)** đầy đủ (Login $\rightarrow$ PIM $\rightarrow$ Add Employee $\rightarrow$ Search $\rightarrow$ Delete).
4. **Phần mở rộng**: Tích hợp **TestScreenshotListener** tự động chụp ảnh màn hình khi có lỗi kiểm thử, lưu trữ trong thư mục `screenshots/`.

---

## 1. Cấu trúc thư mục dự án

```
Buoi_10/
├── pom.xml                                     # Cấu hình Maven (Selenium 4, TestNG, Commons IO, Surefire Plugin)
├── testng.xml                                  # File Suite TestNG cấu hình thực thi & tích hợp Listener
├── src/
│   ├── base/
│   │   ├── BaseTest.java                       # BaseTest quản lý WebDriver & Server nhúng
│   │   └── BasePage.java                       # BasePage chứa Explicit Wait, click, sendKeys, jsClick
│   ├── listeners/
│   │   └── TestScreenshotListener.java         # Tự động chụp ảnh màn hình khi có test case bị FAILED
│   ├── utils/
│   │   └── ShopeeMockServer.java               # Server thương mại điện tử chuẩn giao diện Shopee Việt Nam
│   ├── pages/
│   │   ├── shopee/
│   │   │   ├── ShopeeHomePage.java             # Page Object chọn sản phẩm, biến thể & thêm giỏ hàng
│   │   │   └── ShopeeCartPage.java             # Page Object giỏ hàng, cập nhật số lượng, xóa món
│   │   ├── facebook/
│   │   │   └── FacebookRegisterPage.java       # Page Object biểu mẫu đăng ký tài khoản Facebook
│   │   └── orangehrm/
│   │       ├── OrangeHrmLoginPage.java         # Page Object đăng nhập OrangeHRM
│   │       └── OrangeHrmPimPage.java           # Page Object quản lý nhân sự PIM E2E
│   └── tests/
│       ├── ShopeeCartTest.java                 # 3 test cases Thêm vào giỏ hàng Shopee
│       ├── FacebookRegisterTest.java           # Test Đăng ký tài khoản Facebook mới
│       └── OrangeHrmE2ETest.java               # Test luồng nhân sự E2E trên OrangeHRM
└── README.md                                   # Tài liệu hướng dẫn
```

---

## 2. Chi tiết các ca kiểm thử (Test Cases)

### 1. Shopee Việt Nam - Chức năng Thêm vào giỏ hàng (`ShopeeCartTest.java`)
- **Test case 1**: `testAddSingleProductToCart` - Thêm một sản phẩm đơn lẻ (Áo Thun Cotton Basic) vào giỏ hàng. Khẳng định số lượng hiển thị trên biểu tượng giỏ hàng tăng chính xác thêm 1 đơn vị.
- **Test case 2**: `testAddVariationProductToCart` - Thêm sản phẩm có biến thể đa dạng (Giày Thể Thao: chọn màu `Đen`, kích cỡ `41`, số lượng `2`). Khẳng định thông báo thành công và số lượng trên badge giỏ hàng tăng thêm 2 đơn vị.
- **Test case 3**: `testUpdateAndRemoveFromCart` - Mở trang giỏ hàng, cập nhật số lượng sản phẩm lên 3, sau đó bấm nút xóa sản phẩm và xác nhận thông báo `Giỏ hàng của bạn còn trống`.

### 2. Facebook - Tạo tài khoản mới (`FacebookRegisterTest.java`)
- Nhấp nút `Tạo tài khoản mới` trên trang chủ Facebook.
- Nhập đầy đủ thông tin: Họ, Tên, Số điện thoại/Email, Mật khẩu mới.
- Thao tác chọn Ngày / Tháng / Năm sinh bằng lớp `Select`.
- Thao tác chọn Giới tính bằng `Radio Button`.
- Bấm nút `Đăng ký (Sign Up)` và xác thực phản hồi của hệ thống.

### 3. OrangeHRM - Chu trình quản trị nhân sự PIM E2E (`OrangeHrmE2ETest.java`)
- Đăng nhập hệ thống với quyền `Admin`.
- Điều hướng vào phân hệ **PIM**, chọn tab **Add Employee**.
- Tạo một nhân viên mới và xác nhận hệ thống điều hướng vào trang hồ sơ cá nhân.
- Tìm kiếm nhân viên vừa tạo trong bảng danh sách nhân sự **Employee List**.
- Thực hiện xóa nhân viên khỏi hệ thống để dọn dẹp dữ liệu kiểm thử.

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
*Bất kỳ lỗi kiểm thử nào phát sinh sẽ tự động được lưu ảnh chụp màn hình trong thư mục `screenshots/`.*
