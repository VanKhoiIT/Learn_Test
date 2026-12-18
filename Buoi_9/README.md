# BÀI THỰC HÀNH SỐ 9: KIỂM THỬ HƯỚNG DỮ LIỆU (DATA-DRIVEN TESTING - DDT) VỚI EXCEL VÀ PROPERTIES

Dự án này là bài thực hành số 9 trong học phần **Kiểm thử tự động (Automation Testing)**, triển khai kỹ thuật **Data-Driven Testing (DDT)** chuẩn mực:
1. Đọc cấu hình môi trường từ file `config.properties`.
2. Đọc tập dữ liệu tham số hóa từ file Excel (`.xlsx`) sử dụng thư viện **Apache POI**.
3. Kết nối dữ liệu vào TestNG qua `@DataProvider`.
4. Triển khai đầy đủ 3 kịch bản theo yêu cầu đề bài:
   - **Soạn thư (Compose email)**: Mở mail $\rightarrow$ Login $\rightarrow$ Soạn email $\rightarrow$ Viết nội dung $\rightarrow$ Đính kèm tệp $\rightarrow$ Send email $\rightarrow$ Logout.
   - **Tạo danh bạ (Create contacts)**: Mở mail $\rightarrow$ Login $\rightarrow$ Chọn Contacts $\rightarrow$ Tạo contact $\rightarrow$ Save $\rightarrow$ Logout.
   - **Nhận và đọc thư (Receiving email)**: Mở mail $\rightarrow$ Login $\rightarrow$ Kiểm tra hộp thư $\rightarrow$ Đọc email $\rightarrow$ Logout.
5. **Phần mở rộng**: Tự động ghi kết quả kiểm thử (`Passed` / `Failed`) ngược lại vào file Excel!

---

## 1. Cấu trúc thư mục dự án

```
Buoi_9/
├── pom.xml                                     # Cấu hình Maven (Apache POI 5.2.5, POI-OOXML, Selenium, TestNG)
├── testng.xml                                  # File cấu hình TestNG Suite chạy toàn bộ ca kiểm thử DDT
├── testdata/
│   ├── testdata.xlsx                           # File Excel chứa 3 Sheet: Users, ComposeEmails, Contacts
│   └── test_attachment.txt                     # File văn bản mẫu đính kèm email
├── src/
│   ├── config.properties                       # Cấu hình tham số hệ thống (URL, timeout, browser)
│   ├── base/
│   │   └── BaseTest.java                       # Tự động nạp config, quản lý Webmail Server & WebDriver
│   ├── utils/
│   │   ├── ConfigReader.java                   # Đọc file config.properties
│   │   ├── ExcelUtils.java                     # Đọc dữ liệu thành Object[][] và ghi kết quả ra Excel
│   │   └── WebmailMockServer.java              # Server Webmail nhúng chuẩn nghiệp vụ Gmail AUT
│   ├── pages/
│   │   ├── WebmailLoginPage.java               # Page Object Đăng nhập / Đăng xuất
│   │   ├── ComposeEmailPage.java               # Page Object Soạn thư & Đính kèm file
│   │   ├── ContactsPage.java                   # Page Object Tạo và quản lý liên hệ
│   │   └── InboxPage.java                      # Page Object Hộp thư đến & Chi tiết thư
│   └── tests/
│       ├── ComposeEmailDDTTest.java            # Kịch bản 1: Soạn thư Data-Driven từ Excel & ghi kết quả
│       ├── CreateContactsDDTTest.java          # Kịch bản 2: Tạo Contact Data-Driven từ Excel & ghi kết quả
│       └── ReceivingEmailDDTTest.java          # Kịch bản 3: Nhận & đọc thư cho nhiều người dùng từ Excel
└── README.md                                   # Tài liệu hướng dẫn
```

---

## 2. Chi tiết các Sheets trong file `testdata.xlsx`

| Tên Sheet | Cột dữ liệu | Mô tả |
| :--- | :--- | :--- |
| **`Users`** | `Username`, `Password`, `Role` | Danh sách tài khoản người dùng kiểm thử (Admin, Standard, Viewer). |
| **`ComposeEmails`** | `Recipient`, `Subject`, `BodyText`, `AttachmentName`, `Status` | Dữ liệu soạn thư. Cột `Status` tự động được cập nhật `Passed` sau khi test chạy xong. |
| **`Contacts`** | `ContactName`, `ContactEmail`, `ContactPhone`, `Status` | Dữ liệu thêm mới danh bạ. Cột `Status` tự động được ghi lại `Passed`. |

---

## 3. Hướng dẫn chạy kiểm thử

### Trong Eclipse:
- Chuột phải vào file `testng.xml` $\rightarrow$ **Run As** $\rightarrow$ **TestNG Suite**.
- Hoặc chạy từng file test trong `src/tests/` bằng **Run As** $\rightarrow$ **TestNG Test** (hoặc **Ctrl + F11**).

### Bằng Maven Command Line:
```powershell
# Biên dịch dự án:
mvn compile

# Chạy toàn bộ kiểm thử Data-Driven Testing:
mvn test
```
*Sau khi chạy xong, mở file `testdata/testdata.xlsx` để quan sát các kết quả `Passed` màu xanh lá được ghi nhận tự động vào cột Status!*
