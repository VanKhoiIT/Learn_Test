# DỰ ÁN TỔNG HỢP: KIỂM THỬ AUTOMATIONEXERCISE.COM (CHUẨN BUỔI 7 + 8 + 9 + 10)

Dự án [`Tong_hop`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop) được thiết kế để vừa hoàn thành **3 yêu cầu bài Giữa Kỳ** trên website thật `https://automationexercise.com`, vừa tích hợp **trọn vẹn kiến trúc của Buổi 7, Buổi 8, Buổi 9 và Buổi 10** — đọc hiểu 1 dự án này là hiểu luôn cả 4 buổi.

---

## 1. Bản đồ ánh xạ kiến thức (Đọc 1 bài hiểu luôn Buổi 7 – 8 – 9 – 10)

| Thành phần trong `Tong_hop` | Nguồn kiến thức tương ứng | Bạn học được gì khi đọc file này? |
| :--- | :--- | :--- |
| [`BasePage.java`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop/src/base/BasePage.java) & `src/pages/*` | **Buổi 7 (POM)** | Tách riêng Locators + Actions (không chứa `Assert`), Explicit Wait, `JavascriptExecutor` (`arguments[0]`), `Select` dropdown. |
| [`TestListener.java`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop/src/listeners/TestListener.java) & [`testng.xml`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop/testng.xml) | **Buổi 8 (`CustomTestListener`) + Buổi 10 (`TestScreenshotListener`)** | Dùng `ITestListener` log chi tiết Suite/Test + đo thời gian chạy (ms) + tự chụp ảnh màn hình `TakesScreenshot` vào `screenshots/` khi test Fail. |
| [`AuthTest.java`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop/src/tests/AuthTest.java) & [`SearchProductTest.java`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop/src/tests/SearchProductTest.java) | **Buổi 8 (Negative Tests) + Buổi 10 (E2E Cleanup)** | Không chỉ test luồng đúng (Happy Path) mà còn test sai mật khẩu, tìm từ khóa không tồn tại, và tự xóa dữ liệu test (`Delete Account`) cuối luồng E2E. |
| [`config.properties`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop/src/config.properties) & [`ConfigReader.java`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop/src/utils/ConfigReader.java) | **Buổi 9 (`ConfigReader`)** | Tách toàn bộ URL, đường dẫn file, từ khóa, timeout ra khỏi code Java để dễ bảo trì. |
| [`ExcelUtils.java`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop/src/utils/ExcelUtils.java) & [`DataReader.java`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop/src/utils/DataReader.java) | **Buổi 9 (`ExcelUtils`)** | Data-Driven Testing (`@DataProvider`): đọc `.csv` và `.xls`/`.xlsx`, đồng thời **ghi ngược trạng thái `Passed` (xanh) / `Failed` (đỏ)** vào cột `status` trong `data/users.xls`. |

---

## 2. Cách chạy kiểm thử

* Chạy menu chọn từng test: [`run_test_giuaky.bat`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Tong_hop/run_test_giuaky.bat)
* Hoặc chạy bằng Maven:
  ```powershell
  cd "d:\MY STUDY\HK1_4\AutoTest\Tong_hop"
  mvn clean test
  ```

