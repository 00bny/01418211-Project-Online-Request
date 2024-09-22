package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class Student extends User {
    private String id;
    private UUID facultyUuid;
    private UUID departmentUuid;
    private String email;
    private UUID advisorUuid;
    private Advisor advisor;

    private ArrayList<Faculty> faculties;
    private ArrayList<Department> departments;

//    public Student(String name, String username, String password, String role, String id, String advisorName) {
//        super(name, username, password, role);
//        this.id = id;
//        this.faculty = faculty;
//        this.department = department;
//        this.email = email;
//        this.advisorName = advisorName;
//    }


    public Student(String username, String password, String name, LocalDateTime date, String status, String profile, String role, UUID uuid, String id, UUID facultyUuid, UUID departmentUuid, String email, UUID advisorUuid) {
        super(username, password, name, date, status, profile, role, uuid);
        this.id = id;
        this.facultyUuid = facultyUuid;
        this.departmentUuid = departmentUuid;
        this.email = email;
        this.advisorUuid = advisorUuid;
    }

    public boolean isId(String id) {
        return this.id.equals(id);
    }

    public boolean isUsername(String username) {
        return super.getUsername().equals(username);
    }

    public Faculty findFacultyByUuid(UUID uuid) {
        for(Faculty faculty : faculties) {
            if(faculty.isUuid(uuid)){
                return faculty;
            }
        }
        return null;
    }

    public Department findDepartmentByUuid(UUID uuid) {
        for(Department department : departments) {
            if(department.isUuid(uuid)){
                return department;
            }
        }
        return null;
    }

    public String getId() {
        return id;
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

    public UUID getAdvisorUuid() {
        return advisorUuid;
    }

    public Advisor getAdvisor() {
        return advisor;
    }
}