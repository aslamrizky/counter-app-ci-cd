import static org.junit.Assert.*;
import org.junit.Test;

public class CounterTest {

    @Test
    public void testReset() {
        Counter testCounter = new Counter();
        for (int i = 0; i < 10; i++) {
            testCounter.increment();
        }
        testCounter.reset();
        assertEquals(0, testCounter.getCount());
    }

    @Test
    public void testIncrement() {
        Counter testCounter = new Counter();
        for (int i = 1; i < 10; i++) {
            testCounter.increment();
            assertEquals(i, testCounter.getCount());
        }
    }

    @Test
    public void testDecrement() {
        Counter testCounter = new Counter();
        for (int i = 1; i < 10; i++) {
            testCounter.decrement();
            assertEquals(i * -1, testCounter.getCount());
        }
    }

    @Test
    public void testIncreaseBy() {
        Counter testCounter = new Counter();
        testCounter.increaseBy(10);
        assertEquals(10, testCounter.getCount());
    }

    @Test
    public void testDecreaseBy() {
        Counter testCounter = new Counter();
        testCounter.decreaseBy(5);
        assertEquals(-5, testCounter.getCount());
    }

    @Test
    public void testMultiplyBy() {
        Counter testCounter = new Counter();
        testCounter.increaseBy(4);
        testCounter.multiplyBy(3);
        assertEquals(12, testCounter.getCount());
    }

    @Test
    public void testTriple() {
        Counter testCounter = new Counter();
        testCounter.increaseBy(5);
        testCounter.triple();
        assertEquals(15, testCounter.getCount());
    }

    @Test
    public void testPowerBy() {
        Counter testCounter = new Counter();
        testCounter.increaseBy(2);
        testCounter.powerBy(3);
        assertEquals(8, testCounter.getCount());
    }

    @Test
    public void testSquare() {
        Counter testCounter = new Counter();
        testCounter.increaseBy(4);
        testCounter.square();
        assertEquals(16, testCounter.getCount());
    }

    @Test
    public void testIsCountEven() {
        Counter testCounter = new Counter();
        testCounter.increaseBy(4);
        assertTrue(testCounter.isCountEven());
        testCounter.increment();
        assertFalse(testCounter.isCountEven());
    }
}
