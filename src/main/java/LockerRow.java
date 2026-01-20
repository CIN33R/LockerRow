public class LockerRow {

    // Instance variables (DO NOT MODIFY)
    private Student[] lockers;
    private int count;

    public LockerRow(int capacity) {
        // TODO
        lockers = new Student[capacity];
        count = 0;
    }

    public int lockersUsed() {
        // TODO
        return count;
    }

    public String assignLocker(Student student) {
        // TODO
        if (count == lockers.length) {
            return "No lockers available";
        } else {
            lockers[count] = student;
            count++;
            return "Locker assigned to " + student.getName();
        }
    }

    public String releaseLocker() {
        // TODO
        if (count == 0) {
            return "No lockers to release";
        } else {
            Student toRemove = lockers[0];
            for(int i = 1; i < lockers.length; i++) {

                lockers[i-1] = lockers[i];


            }
            lockers[count-1] = null;
            count--;
            return "Locker released from " + toRemove.getName();
        }
    }
}
