import javax.swing.*;
import java.util.*;
import java.awt.GridLayout;

public class AdminPanel extends JFrame {
    private List<Student> students;
    private List<Lecturer> lecturers;
    private List<Course> courses;

    public AdminPanel() {
        setTitle("Admin Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        students = DataManager.loadStudents();
        lecturers = DataManager.loadLecturers();
        courses = DataManager.loadCourses();

        JButton addStudent = new JButton("Add Student");
        JButton addLecturer = new JButton("Add Lecturer");
        JButton addCourse = new JButton("Add Course");
        JButton logout = new JButton("Logout");

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.add(addStudent);
        panel.add(addLecturer);
        panel.add(addCourse);
        panel.add(logout);
        add(panel);

        addStudent.addActionListener(e -> addStudent());
        addLecturer.addActionListener(e -> addLecturer());
        addCourse.addActionListener(e -> addCourse());
        logout.addActionListener(e -> { new LoginGUI().setVisible(true); dispose(); });
    }

    private void addStudent() {
        String id = JOptionPane.showInputDialog("Enter Student ID:");
        String name = JOptionPane.showInputDialog("Enter Student Name:");
        String pass = JOptionPane.showInputDialog("Enter Password:");
        students.add(new Student(id, name, pass));
        DataManager.saveStudents(students);
        JOptionPane.showMessageDialog(this, "Student added!");
    }

    private void addLecturer() {
        String id = JOptionPane.showInputDialog("Enter Lecturer ID:");
        String name = JOptionPane.showInputDialog("Enter Lecturer Name:");
        String pass = JOptionPane.showInputDialog("Enter Password:");
        lecturers.add(new Lecturer(id, name, pass));
        DataManager.saveLecturers(lecturers);
        JOptionPane.showMessageDialog(this, "Lecturer added!");
    }

    private void addCourse() {
        String code = JOptionPane.showInputDialog("Course Code:");
        String name = JOptionPane.showInputDialog("Course Name:");
        String lecturerId = JOptionPane.showInputDialog("Lecturer ID:");
        courses.add(new Course(code, name, lecturerId));
        DataManager.saveCourses(courses);
        JOptionPane.showMessageDialog(this, "Course added!");
    }
}