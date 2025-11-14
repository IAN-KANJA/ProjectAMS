import java.util.*;
import java.io.Serializable;

public class Lecturer extends User implements Serializable {
    public Lecturer(String id, String name, String password){
        super(id, name, password, "Lecturer");
    } 

    public void uploadGrade(Student student, String courseCode, double grade){
        student.addGrade(courseCode, grade);
    }
}


