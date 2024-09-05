package ku.cs.models;

import java.util.ArrayList;

public class StudentList {
    private ArrayList<Student> students;

    public void addNewStudent(String name, String username, String password, String role, String id, String faculty, String department, String email) {
        name = name.trim();
        username = username.trim();
        password = password.trim();
        role = role.trim();
        id = id.trim();
        faculty = faculty.trim();
        department = department.trim();
        email = email.trim();

        if(!name.isEmpty() && username.isEmpty() && password.isEmpty() && role.isEmpty() && id.isEmpty() && faculty.isEmpty() && department.isEmpty() && email.isEmpty()) {
            Student exist = findStudentById(id);
            if(exist != null) {
                students.add(new Student(name, username, password, role, id, faculty, department, email));
            }
        }
    }

    public Student findStudentById(String id) {
        for (Student student : students) {
            if (student.isId(id)) {
                return student;
            }
        }
        return null;
    }

    public Student findStudentByUsername(String username) {
        for (Student student : students) {
            if (student.isUsername(username)) {
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

}
