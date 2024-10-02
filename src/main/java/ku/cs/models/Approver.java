package ku.cs.models;

import java.util.UUID;

public class Approver {
    private UUID approverUuid;
    private String name;
    private String position;
    private UUID facultyUuid;
    private UUID departmentUuid;

    public Approver(UUID approverUuid, String name, String position, UUID facultyUuid) {
        this.approverUuid = approverUuid;
        this.name = name;
        this.position = position;
        this.facultyUuid = facultyUuid;
    }

    public Approver(UUID approverUuid, String name, String position, UUID facultyUuid, UUID departmentUuid) {
        this.approverUuid = approverUuid;
        this.name = name;
        this.position = position;
        this.facultyUuid = facultyUuid;
        this.departmentUuid = departmentUuid;
    }

    public UUID getApproverUuid() {
        return approverUuid;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public UUID getFacultyUuid() {
        return facultyUuid;
    }

    public UUID getDepartmentUuid() {
        return departmentUuid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
