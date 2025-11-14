import java.io.*;
import java.util.*;

// ========== ATTENDANCE CLASS ==========
class Attendance implements Serializable {
    String studentId;
    String courseCode;
    String date;
    boolean present;

    Attendance(String studentId, String courseCode, String date, boolean present) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.date = date;
        this.present = present;
    }

    @Override
    public String toString() {
        return studentId + " | " + courseCode + " | " + date + " | " + (present ? "Present" : "Absent");
    }
}

// ========== ATTENDANCE MANAGER ==========
class AttendanceManager {
    private static final String FILE_NAME = "attendance.dat";
    private List<Attendance> records;

    AttendanceManager() {
        records = loadRecords();
    }

    // Mark attendance
    public void markAttendance(String studentId, String courseCode, String date, boolean present) {
        records.add(new Attendance(studentId, courseCode, date, present));
        saveRecords();
    }

    // View by student
    public List<Attendance> viewByStudent(String studentId) {
        List<Attendance> result = new ArrayList<>();
        for (Attendance a : records) {
            if (a.studentId.equals(studentId)) result.add(a);
        }
        return result;
    }

    // View by course
    public List<Attendance> viewByCourse(String courseCode) {
        List<Attendance> result = new ArrayList<>();
        for (Attendance a : records) {
            if (a.courseCode.equals(courseCode)) result.add(a);
        }
        return result;
    }

    // Save
    private void saveRecords() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(records);
        } catch (IOException e) {
            System.out.println("Error saving attendance: " + e.getMessage());
        }
    }

    // Load
    @SuppressWarnings("unchecked")
    private List<Attendance> loadRecords() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Attendance>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}