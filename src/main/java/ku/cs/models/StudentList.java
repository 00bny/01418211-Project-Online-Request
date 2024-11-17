package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class StudentList {
    private ArrayList<Student> students;

    public StudentList() {
        students = new ArrayList<>();
    }

    public void addNewStudent(String username, String password, String name, String date, String status, String profile, String role, UUID uuid, String id, UUID facultyUuid, UUID departmentUuid, String email, UUID advisorUuid) {
        Student exist = findStudentByUuid(uuid);
        if (exist == null) {
            students.add(new Student(username, password, name, date, status, profile, role, uuid, id, facultyUuid, departmentUuid, email, advisorUuid));

        }
    }

    public void addNewStudentObject(Student student) {
        if (!students.contains(student) && student != null) {
            students.add(student);
        }
    }

    public Student findStudentByUuid(UUID uuid) {
        for (Student student : students) {
            if (student.isUuid(uuid)) {
                return student;
            }
        }
        return null;
    }

    public Student findStudentBySomePartName(String name) {
        for (Student student : students) {
            if (student.getName().contains(name)) {
                return student;
            }
        }
        return null;
    }


    public Student findStudentById(String id) {
        for (Student student : students) {
            if (student.isId(id)) {
                return student;
            }
        }
        return null;
    }

    public int countStudentByFaculty(UUID uuid) {
        int count = 0;
        for (Student student : students) {
            if (student.getFacultyUuid().equals(uuid)) {
                count += 1;
            }
        }
        return count;
    }

    public int countStudentByDepartment(UUID uuid) {
        int count = 0;
        for (Student student : students) {
            if (student.getDepartmentUuid().equals(uuid)) {
                count += 1;
            }
        }
        return count;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

}
