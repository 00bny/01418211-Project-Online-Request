package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Advisor extends User {
    private UUID facultyUuid;
    private UUID departmentUuid;
    private String email;

//    public Advisor(String name, String username, String password, LocalDateTime role, String faculty, String department, String email) {
//        super(name, username, password, role);
//        this.faculty = faculty;
//        this.department = department;
//        this.email = email;
//    }


    public Advisor(String username, String password, String name, LocalDateTime date, String status, String profile, String role, UUID uuid, UUID facultyUuId, UUID departmentUuid, String email) {
        super(username, password, name, date, status, profile, role, uuid);
        this.facultyUuid = facultyUuId;
        this.departmentUuid = departmentUuid;
        this.email = email;
    }

    public UUID getFacultyUuid() {
        return facultyUuid;
    }

    public UUID getDepartmentUuid() {
        return departmentUuid;
    }

    public String getEmail() {
        return email;
    }
}
