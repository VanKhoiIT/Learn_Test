# BÀI TẬP THÊM: KIỂM THỬ ORANGEHRM (CẤU TRÚC GIỐNG HỆT `Tong_hop`)

Dự án [`Bai_Tap_Them`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Bai_Tap_Them) áp dụng **y nguyên 100% kiến trúc của `Tong_hop`** (`BaseTest`, `BasePage`, `ConfigReader`, `ExcelUtils`, `DataReader`, `TestListener`, POM `pages/` & `tests/`) để giải trọn vẹn 2 yêu cầu trên `https://opensource-demo.orangehrmlive.com/`:

1. **Câu I.1 ([`LoginTest.java`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Bai_Tap_Them/src/tests/LoginTest.java))**:
   - Đọc `username` & `password` từ file Excel `data/login_data.xls` qua `@DataProvider` gồm **2 test case** (`1 thành công` và `1 thất bại`), đồng thời tự ghi `Passed` / `Failed` ngược lại vào Excel.
2. **Câu I.2 ([`PimEmployeeTest.java`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Bai_Tap_Them/src/tests/PimEmployeeTest.java))**:
   - Kiểm thử trong **01 test case** tại trang **PIM $\rightarrow$ Employee List**:
     * **a)** Chức năng **`+ Add`** thêm nhân viên mới.
     * **b)** Chức năng **`Search`** tìm lại chính nhân viên vừa thêm trong danh sách.

## Cách chạy
- Double-click [`run_test_menu.bat`](file:///d:/MY%20STUDY/HK1_4/AutoTest/Bai_Tap_Them/run_test_menu.bat) (hoặc chạy riêng `run_test1_login.bat`, `run_test2_pim.bat`).
- Hoặc chạy bằng Maven: `mvn clean test`.

