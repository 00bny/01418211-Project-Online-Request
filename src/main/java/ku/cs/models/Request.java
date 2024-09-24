package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class Request implements Comparable<Request>{
    private LocalDateTime date;
    private String status;
    private String type;
    private UUID uuid;
    private UUID studentUuid;
    private Student student;
    private UUID approverUuid;
    private Approver approver;

    public Request(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid) {
        this.date = date;
        this.status = status;
        this.type = type;
        this.uuid = uuid;
        this.studentUuid = studentUuid;
        this.approverUuid = approverUuid;
    }

    public boolean isUuid(UUID uuid) {
        return this.uuid.equals(uuid);
    }
    public boolean isStudentUuid(UUID studentUuid) {
        return this.studentUuid.equals(studentUuid);
    }

    public LocalDateTime getDate() {
        return date;
    }
    public String getType() {return type;}
    public String getStatus() {
        return status;
    }
    public UUID getUuid() { return uuid; }
    public UUID getStudentUuid() {
        return studentUuid;
    }
    public Student getStudent() {
        return student;
    }
    public UUID getApproverUuid() {
        return approverUuid;
    }
    public Approver getApprover() {
        return approver;
    }

    @Override
    public int compareTo(Request o) {
        return date.compareTo(o.date);
    }
}