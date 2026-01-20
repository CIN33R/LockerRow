import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LockerRowTest {

    @Test
    public void testEmptyRow() {
        LockerRow row = new LockerRow(2);

        assertEquals(0, row.lockersUsed());
        assertEquals("No lockers to release", row.releaseLocker());
    }

    @Test
    public void testAssignAndCapacity() {
        LockerRow row = new LockerRow(2);

        assertEquals("Locker assigned to Alex", row.assignLocker(new Student("Alex")));
        assertEquals("Locker assigned to Jamie", row.assignLocker(new Student("Jamie")));
        assertEquals("No lockers available", row.assignLocker(new Student("Chris")));

        assertEquals(2, row.lockersUsed());
    }

    @Test
    public void testReleaseShiftsCorrectly() {
        LockerRow row = new LockerRow(3);

        row.assignLocker(new Student("Alex"));
        row.assignLocker(new Student("Jamie"));
        row.assignLocker(new Student("Chris"));

        assertEquals("Locker released from Alex", row.releaseLocker());
        assertEquals(2, row.lockersUsed());

        assertEquals("Locker released from Jamie", row.releaseLocker());
        assertEquals(1, row.lockersUsed());

        assertEquals("Locker released from Chris", row.releaseLocker());
        assertEquals(0, row.lockersUsed());
    }

    @Test
    public void testAssignAfterRelease() {
        LockerRow row = new LockerRow(2);

        row.assignLocker(new Student("Ava"));
        row.assignLocker(new Student("Ben"));

        assertEquals("Locker released from Ava", row.releaseLocker());
        assertEquals("Locker assigned to Cleo", row.assignLocker(new Student("Cleo")));

        assertEquals("Locker released from Ben", row.releaseLocker());
        assertEquals("Locker released from Cleo", row.releaseLocker());
    }
}
