# BÀI THỰC HÀNH SỐ 4: THAO TÁC CHECKBOX, RADIO, DROPDOWN & KIỂM THỬ VỚI TESTNG

Dự án này là bài thực hành số 4 trong học phần **Kiểm thử tự động (Automation Testing)**, hướng dẫn chuyên sâu về các kỹ thuật tương tác với các thành phần biểu mẫu giao diện người dùng:
1. Nút chọn radio (`Radio button`).
2. Hộp kiểm (`Checkbox`).
3. Danh sách thả xuống (`Dropdown`) sử dụng lớp hỗ trợ `Select` của Selenium.
4. Xây dựng và thực thi các ca kiểm thử tự động với framework **TestNG** (`@Test`, `@BeforeMethod`, `@AfterMethod`, `Assert`, cấu hình `testng.xml`).

---

## 1. Cấu trúc thư mục dự án

```
Buoi_4/
├── pom.xml                                     # Cấu hình Maven (Selenium 4, WebDriverManager, TestNG 7.9.0)
├── testng.xml                                  # File Suite cấu hình thực thi toàn bộ test cases
├── src/
│   ├── base/
│   │   └── BaseTest.java                       # Lớp cơ sở quản lý vòng đời WebDriver (@BeforeMethod, @AfterMethod)
│   └── tests/
│       ├── Lab1_FindElementRadio.java          # Lab 1: Thao tác findElement với Radio 'Yes'/'No' và Check Button
│       ├── Lab2_FindElementsRadioList.java     # Lab 2: Duyệt danh sách toàn bộ radio bằng findElements
│       ├── Lab3_RadioCheckboxDropdown.java     # Lab 3: Thao tác Radio, Checkbox, Dropdown (Select class) Newtours/Guru99
│       └── Lab4_OrangeHRMTestNG.java           # Lab 4: Kiểm thử tiêu đề và xác thực OrangeHRM bằng TestNG
└── README.md                                   # Tài liệu hướng dẫn chi tiết
```

---

## 2. Chi tiết các bài thực hành (Labs)

### Lab 1: Tương tác Radio Button với `findElement` (`Lab1_FindElementRadio.java`)
- Điều hướng đến `https://demo.guru99.com/test/ajax.html`.
- Dùng `findElement(By.id("yes"))` để click chọn option radio.
- Dùng `findElement(By.id("buttoncheck"))` để gửi sự kiện kiểm tra.
- Sử dụng `Assert.assertTrue(radioYes.isSelected())` để xác nhận radio đã được chọn thành công.

### Lab 2: Lấy danh sách nhiều phần tử với `findElements` (`Lab2_FindElementsRadioList.java`)
- Dùng `findElements(By.name("name"))` để gom tất cả các radio buttons vào một `List<WebElement>`.
- In ra kích thước danh sách `elements.size()`.
- Dùng vòng lặp `for` duyệt qua từng phần tử để trích xuất thuộc tính `value`, `id`, và trạng thái `isSelected()`.

### Lab 3: Xử lý Radio, Checkbox và Dropdown với `Select` (`Lab3_RadioCheckboxDropdown.java`)
- **Radio & Checkbox**: Thử nghiệm trên `https://demo.guru99.com/test/radio.html`. Kiểm tra tính chất loại trừ lẫn nhau của Radio button (chọn nút này thì nút kia uncheck), và tính độc lập của Checkbox (chọn nhiều, bỏ chọn).
- **Dropdown đơn chọn (Select Class)**: Thử nghiệm trên `https://demo.guru99.com/test/newtours/register.php`:
  - `selectByVisibleText("VIETNAM")`
  - `selectByValue("UNITED STATES")`
  - `selectByIndex(10)`
  - Kiểm tra phương thức `isMultiple()` và `getFirstSelectedOption()`.
- **Cụm Dropdown ngày sinh**: Thử nghiệm trên `https://demo.guru99.com/test/facebook.html`.

### Lab 4: Kiểm thử tiêu đề website với TestNG `@Test` (`Lab4_OrangeHRMTestNG.java`)
- Sử dụng các Annotation của TestNG: `@Test(priority = ...)`, `@BeforeMethod`, `@AfterMethod`.
- Kiểm tra tiêu đề website `https://opensource-demo.orangehrmlive.com/` bằng `Assert.assertEquals(actual, expected)`.
- Kiểm tra URL và đăng nhập vào Dashboard bằng các xác thực tự động.

### Phần mở rộng: Cấu hình Test Suite XML (`testng.xml`)
- Gom nhóm toàn bộ 4 lớp kiểm thử vào 1 suite duy nhất để thực thi tự động theo luồng.
- Xuất báo cáo kiểm thử tự động tại thư mục `test-output/index.html`.

---

## 3. Hướng dẫn chạy kiểm thử

### Trong Eclipse:
1. Chuột phải vào file `testng.xml` $\rightarrow$ **Run As** $\rightarrow$ **TestNG Suite**.
2. Hoặc chuột phải vào từng file trong `tests/` $\rightarrow$ **Run As** $\rightarrow$ **TestNG Test** (hoặc **Java Application**).

### Bằng Maven Command Line:
```powershell
# Chạy toàn bộ Test Suite qua Maven Surefire & TestNG:
mvn test

# Hoặc biên dịch dự án:
mvn compile
```
