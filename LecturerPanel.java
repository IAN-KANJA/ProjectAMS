import javax.swing.*;
import java.util.*;
import java.awt.GridLayout;

public class LecturerPanel extends JFrame {
    private Lecturer lecturer;
    private List<Student> students;
    private List<Course> courses;

    public LecturerPanel(Lecturer lecturer) {
        this.lecturer = lecturer;
        students = DataManager.loadStudents();
        courses = DataManager.loadCourses();

        setTitle("Lecturer Dashboard - " + lecturer.getName());
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton uploadGrade = new JButton("Upload Grade");
        JButton markAttendanceBtn = new Button("Mark Attendance");
        JButton logout = new JButton("Logout");

        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.add(uploadGrade);
        panel.add(markAttendanceBtn);
        panel.add(logout);
        add(panel);
    

        uploadGrade.addActionListener(e -> uploadGrade());
        markAttendanceBtn.setOnAction(e -> openMarkAttendanceWindow());
        logout.addActionListener(e -> { new LoginGUI().setVisible(true); dispose(); });
    }

    private void uploadGrade() {
        String studentId = JOptionPane.showInputDialog("Enter Student ID:");
        String courseCode = JOptionPane.showInputDialog("Enter Course Code:");
        double grade = Double.parseDouble(JOptionPane.showInputDialog("Enter Grade:"));

        for (Student s : students) {
            if (s.getId().equals(studentId)) {
                lecturer.uploadGrade(s, courseCode, grade);
                DataManager.saveGrade(studentId, courseCode, grade);
                JOptionPane.showMessageDialog(this, "Grade uploaded!");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Student not found!");
    }
}