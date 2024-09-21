package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class DepartmentOfficer extends User {
    private String facultyId;
    private String departmentId;
    private String email;

//    public DepartmentOfficer(String name, String username, String password, LocalDateTime role, String faculty, String department, String email) {
//        super(name, username, password, role);
//        this.faculty = faculty;
//        this.department = department;
//        this.email = email;
//    }


    public DepartmentOfficer(String username, String password, String name, LocalDateTime date, String status, String profile, String role, UUID uuid, String facultyId, String departmentId, String email) {
        super(username, password, name, date, status, profile, role, uuid);
        this.facultyId = facultyId;
        this.departmentId = departmentId;
        this.email = email;
    }

    public String getFacultyId() { return facultyId; }

    public String getDepartmentId() { return departmentId; }

    public String getEmail() { return email; }

}
