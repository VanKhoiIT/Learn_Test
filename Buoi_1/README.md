# BÀI THỰC HÀNH SỐ 1: CỦNG CỐ JAVA & KIỂM THỬ ĐƠN VỊ VỚI JUNIT 5

Dự án này là bài thực hành mở đầu trong học phần **Kiểm thử tự động (Automation Testing)**, nhằm củng cố các kỹ thuật lập trình Java cốt lõi, lập trình hướng đối tượng (OOP) và thực hành viết Unit Test chuyên sâu với JUnit 5.

---

## 1. Cấu trúc thư mục dự án

```
Buoi_1/
├── pom.xml                               # File cấu hình Maven (JUnit 5, Surefire plugin, TestNG)
├── src/
│   ├── programMain/                      # Mã nguồn chương trình chính
│   │   ├── MathExercises.java            # Cài đặt 7 hàm thuật toán số học
│   │   ├── Shape.java                    # Lớp trừu tượng đại diện hình học
│   │   ├── Triangle.java                 # Lớp hình tam giác kế thừa Shape
│   │   ├── Circle.java                   # Lớp hình tròn kế thừa Shape
│   │   └── Main.java                     # Chương trình chạy minh họa (Ctrl+F11)
│   └── TestCase/                         # Bộ kiểm thử đơn vị JUnit 5
│       ├── MathUtilsTest.java            # Unit test cho 7 bài toán số học
│       ├── ShapeTest.java                # Unit test cho bài 8 OOP (đầy đủ các Annotation)
│       └── Vidu_testcases.csv            # File dữ liệu CSV cho @CsvFileSource
└── README.md                             # Tài liệu hướng dẫn chi tiết
```

---

## 2. Danh sách các bài tập đã cài đặt

### Phần I. Thuật toán Java cốt lõi (`MathExercises.java`)
1. **Bài 1**: `primesSmallerThan(int n)` - Liệt kê tất cả các số nguyên tố nhỏ hơn $n$.
2. **Bài 2**: `firstNPrimes(int n)` - Liệt kê $n$ số nguyên tố đầu tiên.
3. **Bài 3**: `fiveDigitPrimes()` - Liệt kê tất cả các số nguyên tố có 5 chữ số ($10000 \rightarrow 99999$).
4. **Bài 4**: `primeFactors(int n)` - Phân tích số nguyên $n$ thành các thừa số nguyên tố.
5. **Bài 5**: `sumOfDigits(int n)` - Tính tổng các chữ số của một số nguyên $n$.
6. **Bài 6**: `sixDigitPalindromes()` - Tìm các số thuận nghịch (palindrome) có 6 chữ số.
7. **Bài 7**: `fibonacciPrimesSmallerThan(int n)` - Liệt kê các số Fibonacci nhỏ hơn $n$ đồng thời là số nguyên tố.
8. **Bài 8**: Mô hình hóa hướng đối tượng `Shape`, `Triangle`, `Circle` và phương thức trừu tượng tính diện tích `getArea()`.

---

## 3. Thực hành kiểm thử đơn vị với JUnit 5

Các kỹ thuật kiểm thử nâng cao được triển khai đầy đủ trong `ShapeTest.java` và `MathUtilsTest.java`:
- `@Test`: Đánh dấu ca kiểm thử cơ bản.
- `@BeforeAll` & `@AfterAll`: Chạy một lần duy nhất trước và sau tất cả các test case trong class.
- `@BeforeEach` & `@AfterEach`: Chạy trước và sau mỗi test case riêng lẻ để setup và dọn dẹp.
- `@RepeatedTest(n)`: Kiểm thử lặp lại nhiều lần.
- `@ParameterizedTest`: Kiểm thử tham số hóa với nhiều nguồn dữ liệu:
  - `@CsvSource`: Dữ liệu nội dòng.
  - `@CsvFileSource`: Đọc dữ liệu từ file ngoại vi `src/TestCase/Vidu_testcases.csv`.
  - `@MethodSource`: Cung cấp nguồn dữ liệu từ phương thức sinh Stream/Arguments.
- `assertEquals(expected, actual, delta)`: Khẳng định kết quả với ngưỡng sai số cho số thực `float`/`double`.

---

## 4. Hướng dẫn chạy chương trình và kiểm thử

### Cách 1: Chạy bằng Eclipse IDE
1. Mở Eclipse, chọn thư mục workspace `d:\MY STUDY\HK1_4\AutoTest`.
2. Chuột phải vào file `src/programMain/Main.java` $\rightarrow$ **Run As** $\rightarrow$ **Java Application** (hoặc nhấn tổ hợp phím **Ctrl + F11**).
3. Để chạy kiểm thử: Chuột phải vào file `src/TestCase/MathUtilsTest.java` hoặc `src/TestCase/ShapeTest.java` (hoặc chuột phải package `TestCase`) $\rightarrow$ **Run As** $\rightarrow$ **JUnit Test**.

### Cách 2: Chạy kiểm thử tự động bằng Maven (Command Line)
Mở terminal tại thư mục `Buoi_1` và thực hiện:
```powershell
mvn test
```
*Kết quả mong đợi:* Tất cả 22 test cases đều vượt qua thành công (`BUILD SUCCESS`, Failures: 0, Errors: 0).
