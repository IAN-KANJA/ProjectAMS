import javax.swing.*;
import java.util.*;
import java.awt.GridLayout;

public class LoginGUI extends JFrame {
    private JTextField idField;
    private JPasswordField passField;
    private JComboBox<String> roleBox;
    private List<Student> students;
    private List<Lecturer> lecturers;

    public LoginGUI() {
        setTitle("Student Management - Login");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        students = DataManager.loadStudents();
        lecturers = DataManager.loadLecturers();

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.add(new JLabel("User ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Password:"));
        passField = new JPasswordField();
        panel.add(passField);

        panel.add(new JLabel("Role:"));
        roleBox = new JComboBox<>(new String[]{"Student", "Lecturer", "Admin"});
        panel.add(roleBox);

        JButton login = new JButton("Login");
        panel.add(login);
        JButton exit = new JButton("Exit");
        panel.add(exit);
        add(panel);

        login.addActionListener(e -> login());
        exit.addActionListener(e -> System.exit(0));
    }

    private void login() {
        String id = idField.getText();
        String password = new String(passField.getPassword());
        String role = (String) roleBox.getSelectedItem();

        if (role.equals("Admin")) {
            if (id.equals("admin") && password.equals("admin")) {
                new AdminPanel().setVisible(true);
                dispose();
                return;
            }
        } else if (role.equals("Student")) {
            for (Student s : students) {
                if (s.getId().equals(id) && s.getPassword().equals(password)) {
                    new StudentPanel(s).setVisible(true);
                    dispose();
                    return;
                }
            }
        } else if (role.equals("Lecturer")) {
            for (Lecturer l : lecturers) {
                if (l.getId().equals(id) && l.getPassword().equals(password)) {
                    new LecturerPanel(l).setVisible(true);
                    dispose();
                    return;
                }
            }
        }
        JOptionPane.showMessageDialog(this, "Invalid credentials!");
    }
}