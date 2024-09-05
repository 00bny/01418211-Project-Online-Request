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
        if (!id.isEmpty() && !faculty.isEmpty()) {
            Student exist = findStudentById(id);
            if (exist == null) {
                students.add(new Student(name, id, faculty, department, email, advisorName));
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

    public ArrayList<Student> getStudents() {
        return students;
    }

    public Student findStudentByObject(Student s) {
        if (students.contains(s)) {
            return s;
        }
        return null;
    }

}
