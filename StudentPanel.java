import javax.swing.*;
import java.util.*;
import java.awt.GridLayout;

public class StudentPanel extends JFrame {
    private Student student;
    private Map<String, Map<String, Double>> allGrades;

    public StudentPanel(Student student) {
        this.student = student;
        allGrades = DataManager.loadGrades();

        setTitle("Student Dashboard - " + student.getName());
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton viewGrades = new JButton("View My Grades");
        JButton viewAttendanceBtn = new Button("View Attendance");
        JButton logout = new JButton("Logout");


        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.add(viewGrades);
        panel.add(viewAttendanceBtn);
        panel.add(logout);
        add(panel);
        
       

     
        
    
        viewGrades.addActionListener(e -> showGrades());
        viewAttendanceBtn.setOnAction(e -> openViewAttendanceWindow());
        logout.addActionListener(e -> { new LoginGUI().setVisible(true); dispose(); });
    }

    private void showGrades() {
        if (!allGrades.containsKey(student.getId())) {
            JOptionPane.showMessageDialog(this, "No grades found yet!");
            return;
        }
        Map<String, Double> grades = allGrades.get(student.getId());
        StringBuilder sb = new StringBuilder();
        for (String course : grades.keySet()) {
            sb.append(course).append(": ").append(grades.get(course)).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Your Grades", JOptionPane.INFORMATION_MESSAGE);
    }
}