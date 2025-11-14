import java.io.Serializable;

public class Course implements Serializable {
    private String code;
    private String name;
    private String lecturerId;

    public Course(String code, String name, String lecturerId) {
        this.code = code;
        this.name = name;
        this.lecturerId = lecturerId;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getLecturerId() { return lecturerId; }

    @Override
    public String toString() {
        return code + "," + name + "," + lecturerId;
    }
}