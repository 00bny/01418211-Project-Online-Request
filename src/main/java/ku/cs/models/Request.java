package ku.cs.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Request implements Comparable<Request>{
    private String date;
    private String status;
    private String secondStatus;
    private String type;
    private UUID uuid;
    private UUID studentUuid;
    private UUID approverUuid;
    private String rejectionReason;

    public Request(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason) {
        this.date = date;
        this.status = status;
        this.secondStatus = secondStatus;
        this.type = type;
        this.uuid = uuid;
        this.studentUuid = studentUuid;
        this.approverUuid = approverUuid;
        this.rejectionReason = rejectionReason;
    }

    public boolean isUuid(UUID uuid) {
        return this.uuid.equals(uuid);
    }
    public boolean isStudentUuid(UUID studentUuid) {
        return this.studentUuid.equals(studentUuid);
    }

    public String getDate() {
        return date;
    }
    public String getType() {return type;}
    public String getStatus() {
        return status;
    }

    public String getSecondStatus() {
        return secondStatus;
    }

    public UUID getUuid() { return uuid; }
    public UUID getStudentUuid() {
        return studentUuid;
    }
    public UUID getApproverUuid() {
        return approverUuid;
    }
    public String getRejectionReason() {return rejectionReason;}

    @Override
    public int compareTo(Request o) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy'T'HH:mm:ss");
        LocalDateTime date1 = LocalDateTime.parse(this.date, formatter);
        LocalDateTime date2 = LocalDateTime.parse(o.date, formatter);
        return date1.compareTo(date2);
    }

}