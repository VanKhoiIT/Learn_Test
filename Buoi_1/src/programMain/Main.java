package programMain;

import java.util.List;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 1 - KIỂM THỬ ĐƠN VỊ VỚI JUNIT 5 & CỦNG CỐ JAVA
 * Lớp Main: Chạy minh họa 8 bài toán củng cố NNLT Java trong đề cương
 * ==============================================================================
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println(" BÀI THỰC HÀNH 1: CỦNG CỐ JAVA VÀ KIỂM THỬ JUNIT 5");
        System.out.println("==========================================================");

        // 1. Số nguyên tố nhỏ hơn n
        int n1 = 20;
        List<Integer> primes1 = MathExercises.primesSmallerThan(n1);
        System.out.println("1. Các số nguyên tố nhỏ hơn " + n1 + ": " + primes1);

        // 2. n số nguyên tố đầu tiên
        int n2 = 10;
        List<Integer> primes2 = MathExercises.firstNPrimes(n2);
        System.out.println("2. " + n2 + " số nguyên tố đầu tiên: " + primes2);

        // 3. Số nguyên tố có 5 chữ số
        List<Integer> primes3 = MathExercises.fiveDigitPrimes();
        System.out.println("3. Số lượng số nguyên tố có 5 chữ số: " + primes3.size() 
                + " (Số đầu: " + primes3.get(0) + ", Số cuối: " + primes3.get(primes3.size() - 1) + ")");

        // 4. Phân tích n thành thừa số nguyên tố
        int n4 = 60;
        List<Integer> factors = MathExercises.primeFactors(n4);
        System.out.println("4. Phân tích " + n4 + " thành thừa số nguyên tố: " + factors);

        // 5. Tổng các chữ số của n
        int n5 = 12345;
        int sumDigits = MathExercises.sumOfDigits(n5);
        System.out.println("5. Tổng các chữ số của " + n5 + ": " + sumDigits);

        // 6. Số thuận nghịch có 6 chữ số
        List<Integer> palindromes = MathExercises.sixDigitPalindromes();
        System.out.println("6. Số lượng số thuận nghịch có 6 chữ số: " + palindromes.size() 
                + " (Ví dụ số đầu: " + palindromes.get(0) + ", số cuối: " + palindromes.get(palindromes.size() - 1) + ")");

        // 7. Số Fibonacci nhỏ hơn n là số nguyên tố
        int n7 = 50;
        List<Integer> fiboPrimes = MathExercises.fibonacciPrimesSmallerThan(n7);
        System.out.println("7. Các số Fibonacci nhỏ hơn " + n7 + " là số nguyên tố: " + fiboPrimes);

        // 8. Tính diện tích tam giác và hình tròn (OOP)
        System.out.println("\n8. Tính diện tích OOP:");
        Triangle triangle = new Triangle("Hình tam giác T1", 10.0f, 5.0f);
        System.out.println("   + " + triangle.getName() + " (Đáy: " + triangle.getBase() 
                + ", Chiều cao: " + triangle.getHeight() + ") -> Diện tích: " + triangle.getArea());

        Circle circle = new Circle("Hình tròn C1", 5.0f);
        System.out.println("   + " + circle.getName() + " (Bán kính: " + circle.getRadius() 
                + ") -> Diện tích: " + circle.getArea());

        System.out.println("\n-> Chạy 'mvn test' hoặc kích hoạt JUnit trên Eclipse để chạy bộ kiểm thử tự động!");
    }
}
