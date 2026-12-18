# BÀI THỰC HÀNH SỐ 6: CÁC THAO TÁC NÂNG CAO VỚI ACTIONS, ROBOT CLASS & XỬ LÝ ALERT, POPUP, IFRAME

Dự án này là bài thực hành số 6 trong học phần **Kiểm thử tự động (Automation Testing)**, giải quyết các tình huống tương tác phức tạp trong kiểm thử web:
1. **Lớp Actions**: Thao tác chuột và bàn phím nâng cao (`contextClick`, `doubleClick`, `dragAndDrop`, `moveToElement`, `keyDown`/`keyUp`).
2. **Lớp Robot (`java.awt.Robot`)**: Mô phỏng sự kiện phần cứng hệ thống (phím tắt `Ctrl + V`, phím `Enter`, cuộn con lăn `mouseWheel`).
3. **Xử lý JavaScript Alert**: Hộp thoại cảnh báo (`Simple Alert`), hộp thoại xác nhận (`Confirm Alert`), và hộp thoại nhập liệu (`Prompt Alert`).
4. **Xử lý Popup Window & Multi-Tabs**: Quản lý nhiều cửa sổ qua `getWindowHandle()`, `getWindowHandles()`, `switchTo().window()`.
5. **Xử lý iFrame**: Điều hướng ngữ cảnh vào khung nhúng và thoát về trang chủ qua `switchTo().frame()` và `switchTo().defaultContent()`.

---

## 1. Cấu trúc thư mục dự án

```
Buoi_6/
├── pom.xml                                     # Cấu hình Maven (Selenium 4, WebDriverManager, TestNG, Surefire)
├── testng.xml                                  # File Suite TestNG thực thi toàn bộ 5 bài lab
├── src/
│   ├── base/
│   │   └── BaseTest.java                       # Quản lý khởi tạo WebDriver chuẩn
│   └── tests/
│       ├── Lab1_ActionsClassTest.java          # Lab 1: Right Click, Double Click, Drag and Drop, Shift Keys
│       ├── Lab2_RobotClassTest.java            # Lab 2: Điều khiển phần cứng bàn phím và chuột với Robot class
│       ├── Lab3_AlertHandlingTest.java         # Lab 3: Xử lý Simple Alert, Confirm Alert, Prompt Alert
│       ├── Lab4_PopupWindowTest.java           # Lab 4: Chuyển đổi giữa nhiều cửa sổ con và cha (Popup Windows)
│       └── Lab5_IFrameHandlingTest.java        # Lab 5: Đếm và tương tác với các thẻ iframe nhúng
└── README.md                                   # Tài liệu hướng dẫn chi tiết
```

---

## 2. Chi tiết các bài thực hành (Labs)

### Lab 1: Tương tác nâng cao với Actions Class (`Lab1_ActionsClassTest.java`)
- **Right Click & Double Click**: Thử nghiệm trên `https://demo.guru99.com/test/simple_context_menu.html`. Dùng `actions.contextClick()` để mở context menu và `actions.doubleClick()` để kích hoạt cảnh báo.
- **Drag and Drop**: Thử nghiệm trên `https://demo.guru99.com/test/drag_drop.html`. Kéo khối `BANK` và số tiền `5000` thả chính xác vào ô `Account` và `Amount`.
- **Keyboard Shift**: Nhấn giữ `Keys.SHIFT` khi gõ để tự động in hoa chuỗi văn bản.

### Lab 2: Điều khiển ngoại vi hệ thống với Robot Class (`Lab2_RobotClassTest.java`)
- Sử dụng `java.awt.Toolkit` đẩy văn bản vào Clipboard hệ thống.
- Sử dụng `java.awt.Robot` nhấn tổ hợp phím `Ctrl + V` để paste dữ liệu vào ô tìm kiếm.
- Nhấn phím `KeyEvent.VK_ENTER` để gửi yêu cầu tìm kiếm.
- Cuộn con lăn chuột với `robot.mouseWheel(5)`.

### Lab 3: Xử lý các loại Alert (`Lab3_AlertHandlingTest.java`)
- **Confirm Alert**: Nhận diện thông báo xác nhận xóa khách hàng, thử nghiệm bấm `Cancel` (`dismiss()`) và bấm `OK` (`accept()`).
- **Simple Alert**: Đọc nội dung thông báo xóa thành công (`getText()`) và đóng alert (`accept()`).
- **Prompt Alert**: Tiêm prompt và dùng `alert.sendKeys("tên")` để điền dữ liệu vào alert trước khi chấp nhận.

### Lab 4: Xử lý Popup Window (`Lab4_PopupWindowTest.java`)
- Lưu ID cửa sổ gốc với `driver.getWindowHandle()`.
- Mở liên kết sinh popup, lấy toàn bộ danh sách ID với `driver.getWindowHandles()`.
- Chuyển quyền điều khiển bằng `driver.switchTo().window(childWindowId)`.
- Thực hiện submit form trong popup, đóng popup với `driver.close()`.
- Trả quyền điều khiển về cửa sổ ban đầu: `driver.switchTo().window(mainWindowId)`.

### Lab 5: Xử lý khung nhúng iFrame (`Lab5_IFrameHandlingTest.java`)
- Đếm tổng số iframe trên trang: `driver.findElements(By.tagName("iframe")).size()`.
- Chuyển vào iframe: `driver.switchTo().frame(targetFrame)`.
- Thực hiện thao tác trong khung con, sau đó quay lại trang chính: `driver.switchTo().defaultContent()`.

---

## 3. Hướng dẫn chạy kiểm thử

### Trong Eclipse:
- Chuột phải vào `testng.xml` $\rightarrow$ **Run As** $\rightarrow$ **TestNG Suite**.
- Hoặc chạy từng file Java trong package `tests` bằng **Run As** $\rightarrow$ **TestNG Test** (hoặc **Java Application**).

### Bằng Maven Command Line:
```powershell
# Biên dịch dự án:
mvn compile

# Chạy toàn bộ Test Suite với TestNG:
mvn test
```
