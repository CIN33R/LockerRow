# LockerRow Mini Project (Two Classes + 1D Arrays)

## Goal
This project checks your ability to:
- work with a 1D array
- track how many elements are currently in use
- shift elements in an array when one is removed
- write constructors and methods that update object state

You will edit **only**:
- `src/main/java/Student.java`
- `src/main/java/LockerRow.java`

Do **not** edit test files or Gradle files.

---

## The Scenario
A school has a row of lockers that can be assigned to students.

Each locker row has a fixed number of lockers.  
Students are assigned lockers in the order they request one.

When a student leaves, their locker is freed and the remaining students shift forward.

---

## Class 1: Student

### Instance Variables (already declared)
- `name` (String)

---

### Constructor
```java
public Student(String name)
```

### Method
```java
public String getName()
```
Returns the student’s `name`

## Class 2: LockerRow
### Instance Variables (already declared)
- `lockers` (`Student[]`)
- `count` (int)
 
#### `count` represents how many lockers are currently assigned.

#### Valid students are stored in:
- `lockers[0]` through `lockers[count - 1]`

### Constructor
```java
public LockerRow(int capacity)
```

#### When a `LockerRow` is created:
- `lockers` is a new `Student[]` with length `capacity`
- `count` starts at `0`

### Method 1: Lockers Used
```java
public int lockersUsed()
```
- Returns the number of lockers currently assigned

### Method 2: Assign Locker
```java
public String assignLocker(Student student)
```

#### Rules
- If all lockers are full (`count == lockers.length`):
- - return `"No lockers available"`
- - do not change anything
- Otherwise:
- - assign the student to the next available locker
- - increase `count`
- - return `"Locker assigned to Alex"`

### Method 3: Release Locker
```java
public String releaseLocker()
```
#### Rules
- If no lockers are assigned (`count == 0`):
- - return `"No lockers to release"`
- Otherwise:
- - the student leaving is the one in `lockers[0]`
- - shift all remaining students one position left
- - set the last used position to `null`
- - decrease `count`
- - return `"Locker released from Alex"`

## Examples
```java
LockerRow row = new LockerRow(2);

row.assignLocker(new Student("Alex"));
// Locker assigned to Alex

row.assignLocker(new Student("Jamie"));
// Locker assigned to Jamie

row.assignLocker(new Student("Chris"));
// No lockers available

row.lockersUsed();
// 2

row.releaseLocker();
// Locker released from Alex

row.releaseLocker();
// Locker released from Jamie

row.releaseLocker();
// No lockers to release
```

### Notes

- You must use a 1D array (`Student[]`), not an ArrayList.
- Output strings must match exactly.
- Do not add or remove methods.
- Do not edit test or Gradle files.