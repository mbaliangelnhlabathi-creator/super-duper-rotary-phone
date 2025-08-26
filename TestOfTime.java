//Nhlabathi Mbali
//2025/08/20
//





import org.junit.Test;
import static org.junit.Assert.*;

public class TestOfTime {
    
    // Test 1: Check that a Time object stores the correct time value
    @Test
    public void testTimeStoresCorrectValue() {
        Time time = new Time("13:45:30");
        assertEquals("13:45:30", time.toString());
    }
    
    // Test 2: Check subtraction of earlier time from later time
    @Test
    public void testSubtractEarlierFromLater() {
        Time later = new Time("14:30:00");
        Time earlier = new Time("13:15:00");
        Duration result = later.subtract(earlier);
        assertEquals(75, result.intValue("minute"));
    }
    
    // Test 3: Check subtraction of time from itself
    @Test
    public void testSubtractSameTime() {
        Time time = new Time("10:00:00");
        Duration result = time.subtract(time);
        assertEquals(0, result.intValue("minute"));
    }
    
    // Test 4: Check intValue with milliseconds
    @Test
    public void testDurationMilliseconds() {
        Duration duration = new Duration("second", 5); // 5 seconds
        assertEquals(5000, duration.intValue("millisecond"));
    }
    
    // Test 5: Check intValue with seconds
    @Test
    public void testDurationSeconds() {
        Duration duration = new Duration("minute", 2); // 2 minutes
        assertEquals(120, duration.intValue("second"));
    }
    
    // Test 6: Check intValue with minutes
    @Test
    public void testDurationMinutes() {
        Duration duration = new Duration("hour", 1); // 1 hour
        assertEquals(60, duration.intValue("minute"));
    }
    
    // Test 7: Check intValue with hours
    @Test
    public void testDurationHours() {
        Duration duration = new Duration("hour", 3); // 3 hours
        assertEquals(3, duration.intValue("hour"));
    }
}