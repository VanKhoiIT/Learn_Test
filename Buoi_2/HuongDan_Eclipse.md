# HƯỚNG DẪN TÌM HIỂU VÀ SỬ DỤNG IDE ECLIPSE TRONG KIỂM THỬ TỰ ĐỘNG

Tài liệu này được biên soạn cho mục **"Nội dung bổ sung 1: Quan sát màn hình và tìm hiểu các chức năng của IDE Eclipse"** trong **Bài thực hành số 2**.

---

## 1. Tổng quan giao diện Eclipse IDE

Giao diện chính của Eclipse bao gồm các thành phần quan trọng sau:

| Thành phần | Tên tiếng Anh | Chức năng chính |
| :--- | :--- | :--- |
| **Thanh Menu & Toolbar** | Menu Bar & Toolbar | Chứa các menu lệnh (File, Edit, Navigate, Run, Project, Window, Help) và các nút tắt như Save, Run, Debug. |
| **Khung quản lý dự án** | Package Explorer / Project Explorer | Hiển thị cấu trúc cây thư mục của project, các package, file `.java`, `pom.xml`, thư viện phụ thuộc (`JRE System Library`, `Maven Dependencies`). |
| **Khung soạn thảo** | Code Editor | Nơi viết mã nguồn Java, hỗ trợ gợi ý code (IntelliSense qua `Ctrl + Space`), cảnh báo lỗi cú pháp thời gian thực. |
| **Khung Console** | Console View | Hiển thị luồng xuất chuẩn (`System.out.println`), nhật ký ghi log và thông báo lỗi (`System.err`, Exception stack trace). |
| **Khung Outline** | Outline View | Liệt kê nhanh danh sách các thuộc tính (fields), phương thức (methods) và cấu trúc của lớp Java hiện hành. |
| **Khung Problems / Markers** | Problems View | Tổng hợp tất cả lỗi biên dịch (Errors) và cảnh báo (Warnings) trong toàn bộ workspace. |

---

## 2. Các phím tắt quan trọng nhất trong Eclipse

- **Ctrl + F11**: Chạy chương trình hiện tại (**Run As Java Application / JUnit**).
- **F11**: Chạy chương trình ở chế độ gỡ lỗi (**Debug Mode**).
- **Ctrl + Space**: Bật gợi ý mã nguồn tự động (Auto-completion).
- **Ctrl + Shift + O**: Tự động tổ chức và import các thư viện cần thiết, loại bỏ import thừa (Organize Imports).
- **Ctrl + Shift + F**: Tự động định dạng mã nguồn chuẩn đẹp (Format Code).
- **Ctrl + 1**: Quick Fix - gợi ý sửa lỗi nhanh khi có đèn đỏ/vàng cảnh báo.
- **Ctrl + Click** (hoặc nhấn **F3**): Đi thẳng đến khai báo của hàm hoặc lớp (Declaration).
- **Ctrl + Shift + R**: Mở nhanh một file tài nguyên bất kỳ trong workspace (Open Resource).

---

## 3. Quản lý dự án Maven trong Eclipse (M2Eclipse)

1. **Import dự án Maven có sẵn**:
   - Chọn `File` $\rightarrow$ `Import...` $\rightarrow$ gõ tìm `Existing Maven Projects` $\rightarrow$ `Next`.
   - Chọn đường dẫn thư mục chứa file `pom.xml` $\rightarrow$ nhấn `Finish`.
2. **Cập nhật dự án Maven khi sửa `pom.xml`**:
   - Chuột phải vào project $\rightarrow$ `Maven` $\rightarrow$ `Update Project...` (hoặc phím tắt **Alt + F5**).
   - Tích chọn `Force Update of Snapshots/Releases` $\rightarrow$ nhấn `OK`.
3. **Chạy Maven Build từ Eclipse**:
   - Chuột phải vào file `pom.xml` hoặc project $\rightarrow$ `Run As` $\rightarrow$ `Maven test` hoặc `Maven install`.

---

## 4. Cấu hình kiểm thử tự động với Selenium & TestNG trong Eclipse

1. **Cài đặt TestNG Plugin**:
   - `Help` $\rightarrow$ `Eclipse Marketplace...` $\rightarrow$ tìm từ khóa `TestNG` $\rightarrow$ `Install`.
   - Khởi động lại Eclipse khi hoàn tất.
2. **Chạy file cấu hình `testng.xml`**:
   - Chuột phải vào file `testng.xml` $\rightarrow$ `Run As` $\rightarrow$ `TestNG Suite`.
3. **Xem kết quả kiểm thử trên Eclipse**:
   - Tab **Results of running Suite**: Hiển thị trực quan danh sách Passed / Failed / Skipped, thời gian thực thi từng method và chi tiết Assertion Error nếu có.
