package programMain;

import java.util.ArrayList;
import java.util.List;

public class MathExercises {

    // Hàm bổ trợ kiểm tra số nguyên tố
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // 1. Liệt kê tất cả các số nguyên tố nhỏ hơn n
    public static List<Integer> primesSmallerThan(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 2; i < n; i++) {
            if (isPrime(i)) list.add(i);
        }
        return list;
    }

    // 2. Liệt kê n số nguyên tố đầu tiên
    public static List<Integer> firstNPrimes(int n) {
        List<Integer> list = new ArrayList<>();
        int count = 0, num = 2;
        while (count < n) {
            if (isPrime(num)) {
                list.add(num);
                count++;
            }
            num++;
        }
        return list;
    }

    // 3. Liệt kê tất cả các số nguyên tố có 5 chữ số
    public static List<Integer> fiveDigitPrimes() {
        List<Integer> list = new ArrayList<>();
        for (int i = 10000; i <= 99999; i++) {
            if (isPrime(i)) list.add(i);
        }
        return list;
    }

    // 4. Phân tích n thành các thừa số nguyên tố
    public static List<Integer> primeFactors(int n) {
        List<Integer> factors = new ArrayList<>();
        if (n <= 1) return factors;
        for (int i = 2; i * i <= n; i++) {
            while (n % i == 0) {
                factors.add(i);
                n /= i;
            }
        }
        if (n > 1) factors.add(n);
        return factors;
    }

    // 5. Tính tổng các chữ số của một số nguyên n
    public static int sumOfDigits(int n) {
        n = Math.abs(n);
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // 6. Tìm các số thuận nghịch có 6 chữ số
    public static List<Integer> sixDigitPalindromes() {
        List<Integer> result = new ArrayList<>();
        for (int a = 1; a <= 9; a++) {
            for (int b = 0; b <= 9; b++) {
                for (int c = 0; c <= 9; c++) {
                    int num = a * 100000 + b * 10000 + c * 1000 + c * 100 + b * 10 + a;
                    result.add(num);
                }
            }
        }
        return result;
    }

    // 7. Liệt kê các số Fibonacci nhỏ hơn n là số nguyên tố
    public static List<Integer> fibonacciPrimesSmallerThan(int n) {
        List<Integer> list = new ArrayList<>();
        int f0 = 0, f1 = 1;
        while (f1 < n) {
            if (isPrime(f1)) {
                list.add(f1);
            }
            int next = f0 + f1;
            f0 = f1;
            f1 = next;
        }
        return list;
    }
}