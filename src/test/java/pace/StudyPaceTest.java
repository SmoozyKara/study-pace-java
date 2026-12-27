package pace;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudyPaceTest {
    @Test void splitEvenly() {
        assertEquals("4 x 15", StudyPace.plan(60, 4));
    }

    @Test void distributeRemainderFirst() {
        assertEquals("2 x 15 + 5 x 14", StudyPace.plan(100, 7));
    }

    @Test void allowRestDays() {
        assertEquals("2 x 1 + 3 x 0", StudyPace.plan(2, 5));
    }

    @Test void emptyBook() {
        assertEquals("3 x 0", StudyPace.plan(0, 3));
    }

    @Test void rejectNegativePages() {
        assertThrows(IllegalArgumentException.class, () -> StudyPace.plan(-1, 3));
    }

    @Test void rejectZeroDays() {
        assertThrows(IllegalArgumentException.class, () -> StudyPace.plan(10, 0));
    }
}
