package TestCase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import java.util.stream.Stream;
import org.junit.jupiter.api.*;

// Import các class từ package programMain
import programMain.Shape;
import programMain.Triangle;
import programMain.Circle;

class ShapeTest {
    private static int nbTC = 0;
    private static Triangle t;
    private static Circle c;
    
    @BeforeAll
    public static void beforeClass() {
        System.out.println("Before All");
        t = new Triangle("Triangle");
        c = new Circle("Circle");
    }

    @BeforeEach
    public void before() {
        System.out.println("Before TC: " + ++nbTC);
    }
    
    @Test
    void test() {
        t.setBase(10);
        t.setHeight(5);
        c.setRadius(5);
        System.out.println("The area of " + t.getName() + " : " + t.getArea());
        System.out.println("The area of " + c.getName() + " : " + c.getArea());
        
        assertEquals(25.0f, t.getArea(), 0.001);
        assertEquals(78.53982f, c.getArea(), 0.001);
    }

    @RepeatedTest(2)
    void repeatedTest() {
        t.setBase(2);
        t.setHeight(1);
        c.setRadius(5);
        assertEquals(1.0f, t.getArea(), 0.001);
        assertEquals(78.53982f, c.getArea(), 0.001);
    }
    
    @ParameterizedTest
    @CsvSource({
        "2, 10, 10", 
        "100, 2, 100"
    })
    void testWithCSVSource(float base, float height, float area) {
        t.setBase(base);
        t.setHeight(height);
        assertEquals(area, t.getArea(), 0.001);
    }
    
    @ParameterizedTest
    @CsvFileSource(files = "src/TestCase/Vidu_testcases.csv", numLinesToSkip = 1)
    void testWithCSVFile(float base, float height, float area) {
        t.setBase(base);
        t.setHeight(height);
        assertEquals(area, t.getArea(), 0.001);
    }

    @ParameterizedTest
    @MethodSource("baseHeightAreaProvider")
    void testWithMethodSource(float base, float height, float area) {
        t.setBase(base);
        t.setHeight(height);
        assertEquals(area, t.getArea(), 0.001);
    }

    static Stream<Arguments> baseHeightAreaProvider(){
        return Stream.of(
            Arguments.arguments(10000f, 2f, 10000f),
            Arguments.arguments(9999999f, 2f, 9999999f)
        );
    }

    @AfterAll
    public static void afterClass() {
        System.out.println("Total of TCs: " + nbTC);
        System.out.println("After All");
    }
    
    @AfterEach
    public void after() {
        System.out.println("After TC: " + nbTC);
    }
}