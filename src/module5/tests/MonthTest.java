package module5.tests;

import module5.task1.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MonthTest {

    @Test
    void countNumberOfDaysInMonth() {
        Month m = new Month();
        assertEquals(28, m.countNumberOfDaysInMonth(2));
        assertEquals(31, m.countNumberOfDaysInMonth(12));
        assertThrows(IllegalArgumentException.class, () -> m.countNumberOfDaysInMonth(13));
    }
}