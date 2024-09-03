package ku.cs.models;

public class Student {
    private final String name;
    private final String studentId;
    private final String faculty;
    private final String department;
    private final String email;
    private final String advisor;

    public Student(String name, String studentId, String faculty, String department, String email, String advisor) {
        this.name = name;
        this.studentId = studentId;
        this.faculty = faculty;
        this.department = department;
        this.email = email;
        this.advisor = advisor;
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFaculty() {
        return faculty;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public String getAdvisor() {
        return advisor;
    }
}
