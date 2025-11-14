import java.io.*;
import java.util.*;
 
public class DataManager {
    private static final String STUDENT_FILE = "students.txt";
    private static final String LECTURER_FILE = "lecturers.txt";
    private static final String COURSE_FILE = "courses.txt";
    private static final String GRADE_FILE = "grades.txt";

    public static void saveStudents(List<Student> students) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(STUDENT_FILE))) {
            for (Student s : students) w.write(s + "\n");
        } catch (IOException e) { System.out.println(e); }
    }

    public static List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(STUDENT_FILE))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] p = line.split(",");
                students.add(new Student(p[0], p[1], p[2]));
            }
        } catch (IOException e) {}
        return students;
    }

    public static void saveLecturers(List<Lecturer> lecturers) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(LECTURER_FILE))) {
            for (Lecturer l : lecturers) w.write(l + "\n");
        } catch (IOException e) { System.out.println(e); }
    }

    public static List<Lecturer> loadLecturers() {
        List<Lecturer> lecturers = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(LECTURER_FILE))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] p = line.split(",");
                lecturers.add(new Lecturer(p[0], p[1], p[2]));
            }
        } catch (IOException e) {}
        return lecturers;
    }

    public static void saveCourses(List<Course> courses) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(COURSE_FILE))) {
            for (Course c : courses) w.write(c + "\n");
        } catch (IOException e) { System.out.println(e); }
    }

    public static List<Course> loadCourses() {
        List<Course> courses = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(COURSE_FILE))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] p = line.split(",");
                courses.add(new Course(p[0], p[1], p[2]));
            }
        } catch (IOException e) {}
        return courses;
    }

    public static void saveGrade(String studentId, String courseCode, double grade) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(GRADE_FILE, true))) {
            w.write(studentId + "," + courseCode + "," + grade + "\n");
        } catch (IOException e) {}
    }

    public static Map<String, Map<String, Double>> loadGrades() {
        Map<String, Map<String, Double>> gradeMap = new HashMap<>();
        try (BufferedReader r = new BufferedReader(new FileReader(GRADE_FILE))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] p = line.split(",");
                gradeMap.putIfAbsent(p[0], new HashMap<>());
                gradeMap.get(p[0]).put(p[1], Double.parseDouble(p[2]));
            }
        } catch (IOException e) {}
        return gradeMap;
    }
}