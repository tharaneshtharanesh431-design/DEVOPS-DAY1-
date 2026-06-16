import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    void testFactorial0() {
        assertEquals(1, Main.factorial(0));
    }

    @Test
    void testFactorial1() {
        assertEquals(1, Main.factorial(1));
    }

    @Test
    void testFactorial2() {
        assertEquals(2, Main.factorial(2));
    }

    @Test
    void testFactorial3() {
        assertEquals(6, Main.factorial(3));
    }

    @Test
    void testFactorial4() {
        assertEquals(24, Main.factorial(4));
    }

    @Test
    void testFactorial5() {
        assertEquals(120, Main.factorial(5));
    }

    @Test
    void testFactorial6() {
        assertEquals(720, Main.factorial(6));
    }

    @Test
    void testFactorial7() {
        assertEquals(5040, Main.factorial(7));
    }

    @Test
    void testFactorial8() {
        assertEquals(40320, Main.factorial(8));
    }

    @Test
    void testFactorial10() {
        assertEquals(3628800, Main.factorial(10));
    }
}