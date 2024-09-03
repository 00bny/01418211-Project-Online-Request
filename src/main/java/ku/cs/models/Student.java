package ku.cs.models;

public class Student extends User{
    private String id;
    private String faculty;
    private String department;
    private String email;

    public Student(String name, String username, String password, String role, String id, String faculty, String department, String email) {
        super(name, username, password, role);
        this.id = id;
        this.faculty = faculty;
        this.department = department;
        this.email = email;
    }





}
