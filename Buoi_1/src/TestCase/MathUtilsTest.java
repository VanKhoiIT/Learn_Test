package TestCase;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

// Import class từ package programMain
import programMain.MathExercises;

class MathUtilsTest {

    // Test Câu 1
    @Test
    void testPrimesSmallerThan() {
        assertEquals(List.of(2, 3, 5, 7), MathExercises.primesSmallerThan(10));
    }

    // Test Câu 2
    @Test
    void testFirstNPrimes() {
        assertEquals(List.of(2, 3, 5, 7, 11), MathExercises.firstNPrimes(5));
    }

    // Test Câu 3
    @Test
    void testFiveDigitPrimes() {
        List<Integer> primes = MathExercises.fiveDigitPrimes();
        assertFalse(primes.isEmpty());
        assertEquals(10007, primes.get(0));
    }

    // Test Câu 4
    @ParameterizedTest
    @CsvSource({
        "12, '2,2,3'",
        "28, '2,2,7'",
        "13, '13'"
    })
    void testPrimeFactors(int n, String expectedStr) {
        List<Integer> factors = MathExercises.primeFactors(n);
        String actualStr = factors.toString().replaceAll("[\\[\\] ]", "");
        assertEquals(expectedStr, actualStr);
    }

    // Test Câu 5
    @ParameterizedTest
    @CsvSource({
        "1234, 10",
        "0, 0",
        "-505, 10",
        "9999, 36"
    })
    void testSumOfDigits(int n, int expectedSum) {
        assertEquals(expectedSum, MathExercises.sumOfDigits(n));
    }

    // Test Câu 6
    @Test
    void testSixDigitPalindromes() {
        List<Integer> palindromes = MathExercises.sixDigitPalindromes();
        assertEquals(900, palindromes.size());
        assertEquals(100001, palindromes.get(0));
        assertEquals(999999, palindromes.get(palindromes.size() - 1));
    }

    // Test Câu 7
    @Test
    void testFibonacciPrimesSmallerThan() {
        List<Integer> expected = List.of(2, 3, 5, 13);
        assertEquals(expected, MathExercises.fibonacciPrimesSmallerThan(20));
    }
}