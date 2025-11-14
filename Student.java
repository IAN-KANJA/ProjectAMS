import java.util.*;
import java.io.Serializable;

public class Student extends User implements Serializable {
    private Map<String, Double> grades = new HashMap<>();

    public Student (String id, String name, String password){
        super(id, name, password, "Student");
    }
    public void addGrade(String courseCode, double grade){
        grades.put(courseCode, grade);
    }
    public Map<String, Double> getGrades(){
        return  grades;
    }


}



