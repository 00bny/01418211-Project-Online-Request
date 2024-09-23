package ku.cs.models;

import java.util.ArrayList;

public class StudentList {
    private ArrayList<Student> students;

    public StudentList() {
        students = new ArrayList<>();
    }

    public void addNewStudent(String name,String id, String faculty, String department, String email, String advisorName) {
        id = id.trim();
        faculty = faculty.trim();
        department = department.trim();
        email = email.trim();
        advisorName = advisorName.trim();
        if (!id.isEmpty() && !faculty.isEmpty() && !email.isEmpty() && !advisorName.isEmpty()) {
            Student exist = findStudentById(id);
            if (exist == null) {
                students.add(new Student(name, "", "", "", id, faculty, department, email, advisorName));
            }
        }
    }

//    public void addNewStudent(String name, String username, String password, String role, String id, String faculty, String department, String email) {
//        name = name.trim();
//        username = username.trim();
//        password = password.trim();
//        role = role.trim();
//        id = id.trim();
//        faculty = faculty.trim();
//        department = department.trim();
//        email = email.trim();
//
//        if(!name.isEmpty() && username.isEmpty() && password.isEmpty() && role.isEmpty() && id.isEmpty() && faculty.isEmpty() && department.isEmpty() && email.isEmpty()) {
//            Student exist = findStudentById(id);
//            if(exist != null) {
//                students.add(new Student(name, username, password, role, id, faculty, department, email));
//            }
//        }
//    }

    public Student findStudentById(String id) {
        for (Student student : students) {
            if (student.isId(id)) {
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public Student findStudentByUsername(String username) {
        for (Student student : students) {
            if (student.isUsername(username)) {
                return student;
            }
        }
        return null;
    }

    public Student findStudentByObject(Student s) {
        if (students.contains(s)) {
            return s;
        }
        return null;
    }

}
